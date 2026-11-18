package com.ump.finance.api.transaction.dto;

import com.ump.finance.api.transaction.entity.TransactionType;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Filtros para consulta paginada de transações")
public record TransactionFilter(
        @Schema(description = "Filtra pelo tipo da transação", example = "EXPENSE") TransactionType type,
        @Schema(description = "Filtra pela categoria", example = "Alimentacao") @Size(max = 100)
        String category,
        @Schema(description = "Data inicial do período", example = "2026-09-01") @PastOrPresent
        LocalDate startDate,
        @Schema(description = "Data final do período", example = "2026-09-30") LocalDate endData,
        @Schema(description = "Filtra transações vinculadas a pagamentos mensais", example = "false") Boolean isMonthlyPayment
) {
}
