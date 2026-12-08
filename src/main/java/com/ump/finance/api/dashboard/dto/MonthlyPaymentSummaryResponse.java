package com.ump.finance.api.dashboard.dto;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Resumo de pagamentos mensais esperados, pagos e pendentes")
public record MonthlyPaymentSummaryResponse(
        BigDecimal totalExpected, // Soma das mensalidades de todos os membros ativos[cite: 2]
        BigDecimal totalPaid,     // Soma do que realmente foi pago no mês[cite: 2]
        BigDecimal totalPending , // A diferença (Expected - Paid)
        long paidCount,      // sócios ativos com mensalidade paga no mês
        long pendingCount    // sócios ativos sem pagamento no mês
) {}