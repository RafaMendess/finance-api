package com.ump.finance.api.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados para criação de uma conta")
public record RegisterRequest(
        @Schema(description = "E-mail da conta", example = "usuario@exemplo.com", requiredMode = Schema.RequiredMode.REQUIRED) @Email
        @NotBlank
        @Length(max=255)
        String email,
        @Schema(description = "Senha com no mínimo 8 caracteres", example = "SenhaSegura123", requiredMode = Schema.RequiredMode.REQUIRED, format = "password") @NotBlank
        @Length(min = 8)
        @Length(max = 255)
        String password,
        @Schema(description = "Nome de exibição", example = "Maria Silva", requiredMode = Schema.RequiredMode.REQUIRED) @NotBlank
        @Length(max = 255)
        String name,
        @Schema(description = "URL opcional da foto de perfil", example = "https://cdn.exemplo.com/avatar.png") String pictureUrl
) {
}
