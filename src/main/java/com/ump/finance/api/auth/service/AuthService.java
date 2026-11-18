package com.ump.finance.api.auth.service;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.ump.finance.api.auth.dto.*;
import com.ump.finance.api.auth.enums.AuthProvider;
import com.ump.finance.api.auth.security.jwt.JwtService;
import com.ump.finance.api.common.exceptions.EmailAlreadyExistsException;
import com.ump.finance.api.common.exceptions.InvalidCredentialsException;
import com.ump.finance.api.common.utils.StringNormalizer;
import com.ump.finance.api.user.dto.UserResponse;
import com.ump.finance.api.user.entity.User;
import com.ump.finance.api.user.entity.UserCredential;
import com.ump.finance.api.user.mapper.UserMapper;
import com.ump.finance.api.user.repository.UserCredentialRepository;
import com.ump.finance.api.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final UserCredentialRepository userCredentialRepository;
    private final PasswordEncoder passwordEncoder;
    private final RefreshTokenService refreshTokenService;
    private final JwtService jwtService;
    private final UserMapper userMapper;
    private final GoogleTokenVerifierService googleTokenVerifierService;

    @Transactional
    public void register(RegisterRequest dto) {

        String email = StringNormalizer.normalizeEmail(dto.email());

        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = new User();
        user.setEmail(email);
        user.setName(StringNormalizer.trim(dto.name()));
        user.setPictureUrl(StringNormalizer.trimToNull(dto.pictureUrl()));

        UserCredential credential = new UserCredential();
        credential.setProvider(AuthProvider.LOCAL);
        credential.setPasswordHash(
                passwordEncoder.encode(dto.password())
        );
        credential.setUser(user);

        user.getCredentials().add(credential);

        userRepository.save(user);
    }

    @Transactional
    public AuthResponse login(LoginRequest dto) {
        String email = StringNormalizer.normalizeEmail(dto.email());
        User user = userRepository.findByEmail(email).orElseThrow(() ->
                new InvalidCredentialsException("Invalid email or password"));
        ensureUserIsActive(user);

        UserCredential credential = userCredentialRepository
                .findByProviderAndUserEmail(AuthProvider.LOCAL, email)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        boolean passwordMatches = passwordEncoder.matches(dto.password(), credential.getPasswordHash());

        if (!passwordMatches) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        String accessToken = jwtService.generateToken(user);
        String refreshToken = refreshTokenService.createRefreshToken(user);

        UserResponse response = userMapper.toResponse(user);

        return new AuthResponse(
                response,
                accessToken,
                refreshToken,
                jwtService.getExpirationInSeconds()
        );
    }

    @Transactional
    public AuthResponse loginWithGoogle(GoogleLoginRequest dto) {
        GoogleIdToken.Payload payload = googleTokenVerifierService.verify(dto.idToken());

        String providerUserId = payload.getSubject();
        String email = StringNormalizer.normalizeEmail(payload.getEmail());
        String name = StringNormalizer.trim((String) payload.get("name"));
        String picture = (String) payload.get("picture");

        User user = userCredentialRepository
                .findByProviderAndProviderUserId(AuthProvider.GOOGLE, providerUserId)
                .map(UserCredential::getUser)
                .orElseGet(() -> findOrCreateGoogleUser(email, name, picture, providerUserId));
        ensureUserIsActive(user);

        String accessToken = jwtService.generateToken(user);
        String refreshToken = refreshTokenService.createRefreshToken(user);

        return new AuthResponse(
                userMapper.toResponse(user),
                accessToken,
                refreshToken,
                jwtService.getExpirationInSeconds()
        );
    }

    @Transactional
    public AuthResponse refresh(RefreshTokenRequest dto) {
        User user = refreshTokenService.validateAndRotate(dto.refreshToken());
        ensureUserIsActive(user);

        String accessToken = jwtService.generateToken(user);
        String refreshToken = refreshTokenService.createRefreshToken(user);

        UserResponse response = userMapper.toResponse(user);
        return new AuthResponse(
                response,
                accessToken,
                refreshToken,
                jwtService.getExpirationInSeconds()
        );
    }

    @Transactional
    public void logout(RefreshTokenRequest dto) {
        refreshTokenService.revoke(dto.refreshToken());
    }

    @Transactional
    public UserResponse me(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid user"));
        ensureUserIsActive(user);

        return userMapper.toResponse(user);
    }

    private User findOrCreateGoogleUser(String email, String name, String picture, String providerUserId) {
        User user = userRepository.findByEmail(email).orElseGet(() -> {
            User newUser = new User();
            newUser.setEmail(email);
            newUser.setName(name);
            newUser.setPictureUrl(picture);
            return newUser;
        });

        boolean googleCredentialExists = user.getCredentials().stream()
                .anyMatch(credential -> credential.getProvider() == AuthProvider.GOOGLE
                        && providerUserId.equals(credential.getProviderUserId()));

        if (!googleCredentialExists) {
            UserCredential credential = new UserCredential();
            credential.setProvider(AuthProvider.GOOGLE);
            credential.setProviderUserId(providerUserId);
            credential.setUser(user);
            user.getCredentials().add(credential);
        }

        return userRepository.save(user);
    }

    private void ensureUserIsActive(User user) {
        if (!user.isEnabled()) {
            throw new InvalidCredentialsException("Invalid credentials");
        }
    }
}
