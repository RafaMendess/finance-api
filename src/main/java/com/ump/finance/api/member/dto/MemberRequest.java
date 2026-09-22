package com.ump.finance.api.member.dto;

import com.ump.finance.api.common.validation.Phone;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados para criação de um membro")
public record MemberRequest(
        @Schema(description = "Nome completo do membro", example = "Joao da Silva", requiredMode = Schema.RequiredMode.REQUIRED) @NotBlank
        @Size(max = 255)
        String name,
        @Schema(description = "Telefone do membro", example = "11999999999") @Size(max = 30)
        @Phone
        String phone,
        @Schema(description = "Valor mensal da mensalidade", example = "250.00", minimum = "0", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull
        @PositiveOrZero
        @Digits(integer = 8, fraction = 2)
        BigDecimal monthlyFee
) {
}
