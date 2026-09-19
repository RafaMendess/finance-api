package com.ump.finance.api.transaction.dto;

import com.ump.finance.api.transaction.entity.TransactionType;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TransactionFilter(
        TransactionType type,
        @Size(max = 100)
        String category,
        @PastOrPresent
        LocalDate startDate,
        LocalDate endData,
        Boolean isMonthlyPayment
) {
}
