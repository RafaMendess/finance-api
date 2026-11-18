package com.ump.finance.api.member.dto;

import com.ump.finance.api.common.validation.Phone;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Campos opcionais para atualização de um membro")
public record UpdateMemberRequest(
        @Schema(description = "Novo nome completo", example = "Joao da Silva") @Size(max = 255)
        String name,
        @Schema(description = "Novo telefone", example = "11999999999") @Size(max = 30)
        @Phone
        String phone,
        @Schema(description = "Nova mensalidade", example = "300.00", minimum = "0") @Digits(integer = 8, fraction = 2)
        @PositiveOrZero
        BigDecimal monthlyFee
) {
}
