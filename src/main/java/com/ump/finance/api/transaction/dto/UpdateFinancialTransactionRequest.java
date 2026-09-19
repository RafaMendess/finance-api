package com.ump.finance.api.transaction.dto;

import com.ump.finance.api.transaction.entity.TransactionType;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UpdateFinancialTransactionRequest(
        TransactionType type,
        @Size(max = 100) String category,
        String description,
        @Digits(integer = 8, fraction = 2) @PositiveOrZero BigDecimal value,
        LocalDate transactionDate
        ) {
}
