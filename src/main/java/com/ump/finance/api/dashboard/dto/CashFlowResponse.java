package com.ump.finance.api.dashboard.dto;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Entradas e saídas financeiras de um mês")
public record CashFlowResponse(Integer month, BigDecimal income, BigDecimal expense) {
}
