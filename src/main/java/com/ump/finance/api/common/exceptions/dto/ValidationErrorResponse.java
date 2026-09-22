package com.ump.finance.api.common.exceptions.dto;

import java.time.Instant;
import java.util.Map;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Erro de validação dos dados enviados")
public record ValidationErrorResponse(
        @Schema(description = "Código HTTP", example = "400") int status,
        @Schema(description = "Mensagem geral", example = "Validation failed") String message,
        @Schema(description = "Erros indexados pelo nome do campo") Map<String, String> errors,
        @Schema(description = "Data e hora do erro", example = "2026-09-22T12:00:00Z") Instant timestamp
) {
}