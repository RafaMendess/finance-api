package com.ump.finance.api.orgConfig.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record OrganizationConfigRequest(
        @NotNull
        @Max(value = 9999)
        @Min(value = 2000)
        Integer year,
        @NotNull
        @Digits(integer = 8, fraction = 2)
        @PositiveOrZero
        BigDecimal initialBalance
) {
}
