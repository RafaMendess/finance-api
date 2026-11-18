package com.ump.finance.api.payment.dto;

import jakarta.validation.constraints.*;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados para criação de um pagamento mensal")
public record MonthlyPaymentRequest(
         @Schema(description = "Identificador do membro", example = "00000000-0000-0000-0000-000000000002", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull UUID memberId,
         @Schema(description = "Valor do pagamento", example = "250.00", minimum = "0", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2) BigDecimal value,
         @Schema(description = "Mês de referência", example = "9", minimum = "1", maximum = "12", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull @Min(value = 1) @Max(value = 12) Integer month,
         @Schema(description = "Ano de referência", example = "2026", minimum = "2000", maximum = "9999", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull @Min(value =2000) @Max(value= 9999) Integer year,
         @Schema(description = "Data em que o pagamento ocorreu", example = "2026-09-10", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull LocalDate paymentDate,
         @Schema(description = "Gera uma transação financeira vinculada", example = "true", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull boolean generateTransaction
        ) {
}
