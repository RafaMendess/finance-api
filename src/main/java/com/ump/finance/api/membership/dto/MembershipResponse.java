package com.ump.finance.api.membership.dto;

import java.time.LocalDateTime;
import java.util.UUID;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Vínculo de um usuário com a organização")
public record MembershipResponse(
        UUID id,
        UUID userId,
        String username,
        String userEmail,
        String role,
        LocalDateTime createdAt
) {
}
