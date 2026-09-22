package com.ump.finance.api.dashboard.dto;

import com.ump.finance.api.transaction.entity.TransactionType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CategoriesSummaryFilter(
        @NotNull
        @Min(2000)
        Integer year,

        @NotNull
        @Min(1)
        @Max(12)
        Integer month,

        @NotNull
        TransactionType type
) {}
