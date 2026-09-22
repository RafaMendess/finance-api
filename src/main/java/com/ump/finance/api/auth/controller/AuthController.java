package com.ump.finance.api.auth.controller;

import com.ump.finance.api.auth.dto.*;
import com.ump.finance.api.auth.service.AuthService;
import com.ump.finance.api.user.dto.UserResponse;
import com.ump.finance.api.user.entity.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticação")
public class AuthController {
    private final AuthService service;

    @PostMapping("/register")
    @Operation(summary = "Cadastrar usuário", description = "Cria uma conta de usuário e envia o fluxo de verificação de e-mail.")
    public ResponseEntity<Void> register(@RequestBody @Valid RegisterRequest request) {
        this.service.register(request);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @PostMapping("/login")
    @Operation(summary = "Entrar", description = "Autentica com e-mail e senha e retorna tokens JWT.")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginRequest dto) {
        return ResponseEntity.ok(this.service.login(dto));
    }

    @PostMapping("/login/google")
    @Operation(summary = "Entrar com Google", description = "Autentica usando o token de credencial do Google.")
    public ResponseEntity<AuthResponse> loginWithGoogle(@RequestBody @Valid GoogleLoginRequest dto){
        return ResponseEntity.ok(this.service.loginWithGoogle(dto));
    }
    @PostMapping("/refresh")
    @Operation(summary = "Renovar token", description = "Troca um refresh token válido por um novo par de tokens.")
    public ResponseEntity<AuthResponse> refresh(@RequestBody @Valid RefreshTokenRequest dto) {
        return ResponseEntity.ok(this.service.refresh(dto));
    }
    @PostMapping("/logout")
    @Operation(summary = "Sair", description = "Revoga o refresh token informado.")
    public ResponseEntity<Void> logout(@RequestBody @Valid RefreshTokenRequest dto) {
        this.service.logout(dto);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/me")
    @Operation(summary = "Consultar usuário autenticado", description = "Retorna os dados do usuário associado ao token atual.")
    public ResponseEntity<UserResponse> me(@AuthenticationPrincipal User user){
        return ResponseEntity.ok(this.service.me(user.getId()));
    }
}
