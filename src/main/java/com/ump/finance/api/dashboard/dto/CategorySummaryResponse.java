package com.ump.finance.api.dashboard.dto;

import java.math.BigDecimal;

public record CategorySummaryResponse(String category, BigDecimal total) {
}
