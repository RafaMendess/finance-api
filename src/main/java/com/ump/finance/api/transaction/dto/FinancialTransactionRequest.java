package com.ump.finance.api.transaction.dto;

import com.ump.finance.api.transaction.entity.TransactionType;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record FinancialTransactionRequest(
        @NotNull TransactionType type,
        @NotNull @Size(min = 1, max = 100) String category,
        @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2)BigDecimal value,
        String description,
        @NotNull LocalDate transactionDate,
        UUID monthlyPaymentId
        ) {
}
