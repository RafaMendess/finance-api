package com.ump.finance.api.membership.dto;

import com.ump.finance.api.membership.entity.Role;
import jakarta.validation.constraints.NotNull;

public record UpdateMemberRequest(
        @NotNull Role role
) {
}
