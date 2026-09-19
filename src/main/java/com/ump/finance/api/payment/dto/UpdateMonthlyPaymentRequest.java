package com.ump.finance.api.payment.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UpdateMonthlyPaymentRequest(
        @PositiveOrZero @Min(1) @Max(12) Integer month,
        @PositiveOrZero @Min(2000) @Max(9999) Integer year,
        @PositiveOrZero @Digits(integer = 8, fraction = 2)  BigDecimal value,
        LocalDate paymentDate
        ) {
}
