package com.ump.finance.api.membership.dto;

import com.ump.finance.api.membership.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InviteMemberRequest(
        @NotBlank
        @Email
        String email,
        @NotNull
        Role role
) {
}
