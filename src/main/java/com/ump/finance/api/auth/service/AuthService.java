package com.ump.finance.api.auth.service;

import com.ump.finance.api.auth.dto.AuthResponse;
import com.ump.finance.api.auth.dto.LoginRequest;
import com.ump.finance.api.auth.dto.RefreshTokenRequest;
import com.ump.finance.api.auth.dto.RegisterRequest;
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


    @Transactional
    public void register(RegisterRequest dto) {

        String email = StringNormalizer.normalizeEmail(dto.email());

        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = new User();
        user.setEmail(email);
        user.setName(StringNormalizer.trim(dto.name()));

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

        UserCredential credential = userCredentialRepository.
                findByProviderAndUserEmail(AuthProvider.LOCAL, email).
                orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));


        boolean passwordMatches = passwordEncoder.
                matches(dto.password(), credential.getPasswordHash());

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
    public AuthResponse refresh(RefreshTokenRequest dto){
        User user = refreshTokenService.validateAndRotate(dto.refreshToken());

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
    public void logout(RefreshTokenRequest dto){
        refreshTokenService.revoke(dto.refreshToken());
    }
    @Transactional
    public UserResponse me(UUID userId){
        User user = userRepository.findById(userId).
                orElseThrow((()-> new InvalidCredentialsException("Invalid user")));

        return userMapper.toResponse(user);
    }
}
