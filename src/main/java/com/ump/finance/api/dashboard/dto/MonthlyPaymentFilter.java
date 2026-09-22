package com.ump.finance.api.dashboard.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Período do resumo de pagamentos mensais")
public record MonthlyPaymentFilter(
        @NotNull
        @Min(2000)
        Integer year,

        @NotNull
        @Min(1)
        @Max(12)
        Integer month
) {}
