package com.ump.finance.api.transaction.dto;

import com.ump.finance.api.transaction.entity.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Transação financeira registrada")
public record FinancialTransactionResponse(
        UUID id,
        TransactionType type,
        String category,
        BigDecimal value,
        String description,
        LocalDate transactionDate,
        UUID monthlyPaymentId,
        UUID createdBy
)
{
}
