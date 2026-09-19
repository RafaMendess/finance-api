package com.ump.finance.api.payment.dto;

import jakarta.validation.constraints.*;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record MonthlyPaymentRequest(
         @NotNull UUID memberId,
         @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2) BigDecimal value,
         @NotNull @Min(value = 1) @Max(value = 12) Integer month,
         @NotNull @Min(value =2000) @Max(value= 9999) Integer year,
         @NotNull LocalDate paymentDate,
         @NotNull boolean generateTransaction
        ) {
}
