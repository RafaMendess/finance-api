package com.ump.finance.api.auth.dto;

import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Refresh token para renovação ou encerramento da sessão")
public record RefreshTokenRequest(@Schema(description = "Token de renovação", example = "eyJhbGciOiJIUzI1NiIs...") @NotBlank String refreshToken) {
}
