package com.ump.finance.api.transaction.repository.projection;

import java.math.BigDecimal;

public interface CashFlowProjection {

    Integer getMonth();

    BigDecimal getIncome();

    BigDecimal getExpense();
}
