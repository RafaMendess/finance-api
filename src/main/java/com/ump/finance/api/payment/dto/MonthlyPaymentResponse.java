package com.ump.finance.api.payment.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Pagamento mensal registrado")
public record MonthlyPaymentResponse(
        UUID id,
        UUID memberId,
        String memberName,
        UUID registeredById,
        Integer month,
        Integer year,
        BigDecimal value,
        LocalDate paymentDate
) {
}
