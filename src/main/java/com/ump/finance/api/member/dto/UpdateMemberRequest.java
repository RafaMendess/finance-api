package com.ump.finance.api.member.dto;

import com.ump.finance.api.common.validation.Phone;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record UpdateMemberRequest(
        @Size(max = 255)
        String name,
        @Size(max = 30)
        @Phone
        String phone,
        @Digits(integer = 8, fraction = 2)
        @PositiveOrZero
        BigDecimal monthlyFee
) {
}
