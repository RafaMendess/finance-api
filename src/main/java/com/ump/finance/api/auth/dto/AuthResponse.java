package com.ump.finance.api.auth.dto;

import com.ump.finance.api.user.dto.UserResponse;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Resultado da autenticação com usuário e tokens")
public record AuthResponse(
        @Schema(description = "Usuário autenticado") UserResponse user,
        @Schema(description = "Token JWT usado nas requisições", example = "eyJhbGciOiJIUzI1NiIs...") String accessToken,
        @Schema(description = "Token usado para renovar a sessão", example = "eyJhbGciOiJIUzI1NiIs...") String refreshToken,
        @Schema(description = "Validade do access token em segundos", example = "3600") long expiresInSeconds
) {
}
