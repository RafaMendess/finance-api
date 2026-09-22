package com.ump.finance.api.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Credenciais de login")
public record LoginRequest(
        @Schema(description = "E-mail cadastrado", example = "usuario@exemplo.com", requiredMode = Schema.RequiredMode.REQUIRED) @NotBlank
        @Email
        String email,
        @Schema(description = "Senha do usuário", example = "SenhaSegura123", requiredMode = Schema.RequiredMode.REQUIRED, format = "password") @NotBlank
        String password
) {
}
