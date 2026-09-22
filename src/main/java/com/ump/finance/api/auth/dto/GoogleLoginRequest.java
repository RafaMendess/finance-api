package com.ump.finance.api.auth.dto;

import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Credencial do Google usada para autenticação")
public record GoogleLoginRequest(
        @Schema(description = "ID token emitido pelo Google", example = "eyJhbGciOiJSUzI1NiIs...", requiredMode = Schema.RequiredMode.REQUIRED) @NotBlank
        String idToken
) {
}
