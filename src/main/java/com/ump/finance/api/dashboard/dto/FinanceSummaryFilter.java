package com.ump.finance.api.dashboard.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Período do resumo financeiro")
public record FinanceSummaryFilter(
        @Schema(description = "Ano de referência", example = "2026", minimum = "2000", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull
        @Min(2000)
        Integer year,

        @Schema(description = "Mês de referência", example = "9", minimum = "1", maximum = "12", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull
        @Min(1)
        @Max(12)
        Integer month
) {}