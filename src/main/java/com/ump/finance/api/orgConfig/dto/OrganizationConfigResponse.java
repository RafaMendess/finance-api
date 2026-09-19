package com.ump.finance.api.orgConfig.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record OrganizationConfigResponse(
        UUID id,
        UUID organizationId,
        Integer year,
        BigDecimal initialBalance,
        LocalDateTime createdAt
) {}
