package com.ump.finance.api.dashboard.dto;

import java.math.BigDecimal;
import java.util.UUID;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Membro com pagamento mensal pendente")
public record MonthlyPaymentPendingResponse(
        UUID memberId,
        String name,
        BigDecimal expectedValue) {
}
