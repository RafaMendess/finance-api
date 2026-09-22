package com.ump.finance.api.transaction.dto;

import com.ump.finance.api.transaction.entity.TransactionType;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados para criação de uma transação financeira")
public record FinancialTransactionRequest(
        @Schema(description = "Tipo da transação", example = "EXPENSE", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull TransactionType type,
        @Schema(description = "Categoria do lançamento", example = "Alimentacao", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull @Size(min = 1, max = 100) String category,
        @Schema(description = "Valor do lançamento", example = "85.90", minimum = "0", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2)BigDecimal value,
        @Schema(description = "Descrição opcional", example = "Almoço com cliente") String description,
        @Schema(description = "Data do lançamento", example = "2026-09-22", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull LocalDate transactionDate,
        @Schema(description = "Pagamento mensal relacionado, quando aplicável", example = "00000000-0000-0000-0000-000000000003") UUID monthlyPaymentId
        ) {
}
