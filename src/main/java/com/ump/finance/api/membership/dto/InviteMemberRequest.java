package com.ump.finance.api.membership.dto;

import com.ump.finance.api.membership.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Convite para adicionar um usuário à organização")
public record InviteMemberRequest(
        @Schema(description = "E-mail do usuário convidado", example = "colaborador@exemplo.com", requiredMode = Schema.RequiredMode.REQUIRED) @NotBlank
        @Email
        String email,
        @Schema(description = "Papel inicial na organização", example = "MEMBER", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull
        Role role
) {
}
