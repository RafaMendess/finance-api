package com.ump.finance.api.dashboard.dto;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Total financeiro agrupado por categoria")
public record CategorySummaryResponse(String category, BigDecimal total) {
}
