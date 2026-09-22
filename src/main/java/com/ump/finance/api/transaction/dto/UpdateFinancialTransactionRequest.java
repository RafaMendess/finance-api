package com.ump.finance.api.transaction.dto;

import com.ump.finance.api.transaction.entity.TransactionType;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Campos opcionais para atualização de uma transação financeira")
public record UpdateFinancialTransactionRequest(
        @Schema(description = "Novo tipo da transação", example = "INCOME") TransactionType type,
        @Schema(description = "Nova categoria", example = "Salario") @Size(max = 100) String category,
        @Schema(description = "Nova descrição", example = "Recebimento mensal") String description,
        @Schema(description = "Novo valor", example = "5000.00", minimum = "0") @Digits(integer = 8, fraction = 2) @PositiveOrZero BigDecimal value,
        @Schema(description = "Nova data do lançamento", example = "2026-09-22") LocalDate transactionDate
        ) {
}
