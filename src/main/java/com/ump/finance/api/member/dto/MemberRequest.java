package com.ump.finance.api.member.dto;

import com.ump.finance.api.common.validation.Phone;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record MemberRequest(
        @NotBlank
        @Size(max = 255)
        String name,
        @Size(max = 30)
        @Phone
        String phone,
        @NotNull
        @PositiveOrZero
        @Digits(integer = 8, fraction = 2)
        BigDecimal monthlyFee
) {
}
