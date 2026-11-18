package com.ump.finance.api.dashboard.dto;

import com.ump.finance.api.transaction.entity.TransactionType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Filtros do resumo financeiro por categoria")
public record CategoriesSummaryFilter(
        @Schema(description = "Ano de referência", example = "2026", minimum = "2000", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull
        @Min(2000)
        Integer year,

        @Schema(description = "Mês de referência", example = "9", minimum = "1", maximum = "12", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull
        @Min(1)
        @Max(12)
        Integer month,

        @Schema(description = "Tipo de transação", example = "EXPENSE", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull
        TransactionType type
) {}
