package com.ump.finance.api.transaction.repository.projection;

import java.math.BigDecimal;

public interface FinanceSummaryProjection {

    BigDecimal getMonthlyIncome();

    BigDecimal getMonthlyExpense();

    BigDecimal getYearlyIncome();

    BigDecimal getYearlyExpense();
}
