package com.ump.finance.api.member.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record MemberResponse(
        UUID id,
        String name,
        String phone,
        BigDecimal monthlyFee,
        boolean active,
        LocalDateTime createdAt
) {
}
