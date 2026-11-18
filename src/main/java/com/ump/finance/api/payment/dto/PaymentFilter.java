package com.ump.finance.api.payment.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Filtros para listagem de pagamentos mensais")
public record PaymentFilter(
	@Schema(description = "Mês de referência", example = "9", minimum = "1", maximum = "12") Integer month,
	@Schema(description = "Ano de referência", example = "2026", minimum = "2000") Integer year) {
}
