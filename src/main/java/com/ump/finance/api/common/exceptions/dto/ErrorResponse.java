package com.ump.finance.api.common.exceptions.dto;

import java.time.Instant;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Erro retornado pela API")
public record ErrorResponse(
        @Schema(description = "Código HTTP", example = "404") int status,
        @Schema(description = "Mensagem do erro", example = "Organização não encontrada") String message,
        @Schema(description = "Data e hora do erro", example = "2026-09-22T12:00:00Z") Instant timestamp
) {
}
