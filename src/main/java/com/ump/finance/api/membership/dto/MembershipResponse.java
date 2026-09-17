    package com.ump.finance.api.membership.dto;

    import java.time.LocalDateTime;
    import java.util.UUID;

    public record MembershipResponse(
            UUID id,
            UUID userId,
            String username,
            String userEmail,
            String role,
            LocalDateTime createdAt
    ) {}
