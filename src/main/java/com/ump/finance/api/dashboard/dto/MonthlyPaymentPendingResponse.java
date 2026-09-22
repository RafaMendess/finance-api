package com.ump.finance.api.dashboard.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record MonthlyPaymentPendingResponse(
        UUID memberId,
        String name,
        BigDecimal expectedValue) {
}
