package com.ump.finance.api.dashboard.dto;

import java.math.BigDecimal;

public record CashFlowResponse(Integer month, BigDecimal income, BigDecimal expense) {
}
