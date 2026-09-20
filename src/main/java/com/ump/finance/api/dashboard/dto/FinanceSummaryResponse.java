package com.ump.finance.api.dashboard.dto;

import java.math.BigDecimal;

public record FinanceSummaryResponse(
        BigDecimal initialYearBalance,
        BigDecimal monthlyIncome,
        BigDecimal monthlyExpense,
        BigDecimal currentBalance
) {
}
