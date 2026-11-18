package com.ump.finance.api.payment.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Campos opcionais para atualização de um pagamento mensal")
public record UpdateMonthlyPaymentRequest(
        @Schema(description = "Novo mês de referência", example = "9", minimum = "1", maximum = "12") @PositiveOrZero @Min(1) @Max(12) Integer month,
        @Schema(description = "Novo ano de referência", example = "2026", minimum = "2000", maximum = "9999") @PositiveOrZero @Min(2000) @Max(9999) Integer year,
        @Schema(description = "Novo valor", example = "250.00", minimum = "0") @PositiveOrZero @Digits(integer = 8, fraction = 2) BigDecimal value,
        @Schema(description = "Nova data do pagamento", example = "2026-09-10") LocalDate paymentDate
        ) {
}
