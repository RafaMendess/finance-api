package com.ump.finance.api.orgConfig.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Configuração financeira anual da organização")
public record OrganizationConfigRequest(
        @Schema(description = "Ano da configuração", example = "2026", minimum = "2000", maximum = "9999", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull
        @Max(value = 9999)
        @Min(value = 2000)
        Integer year,
        @Schema(description = "Saldo inicial do ano", example = "10000.00", minimum = "0", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull
        @Digits(integer = 8, fraction = 2)
        @PositiveOrZero
        BigDecimal initialBalance
) {
}
