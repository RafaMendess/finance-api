package com.ump.finance.api.dashboard.dto;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Resumo financeiro do período solicitado")
public record FinanceSummaryResponse(
        BigDecimal initialYearBalance,
        BigDecimal monthlyIncome,
        BigDecimal monthlyExpense,
        BigDecimal currentBalance
) {
}
