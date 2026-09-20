package com.ump.finance.api.dashboard.dto;

import java.math.BigDecimal;

public record MonthlyPaymentSummaryResponse(
        BigDecimal totalExpected, // Soma das mensalidades de todos os membros ativos[cite: 2]
        BigDecimal totalPaid,     // Soma do que realmente foi pago no mês[cite: 2]
        BigDecimal totalPending   // A diferença (Expected - Paid)
) {}