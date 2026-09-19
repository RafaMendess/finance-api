package com.ump.finance.api.payment.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record MonthlyPaymentResponse(
        UUID id,
        UUID memberId,
        String memberName,
        UUID registeredById,
        Integer month,
        Integer year,
        BigDecimal value,
        LocalDate paymentDate
) {
}
