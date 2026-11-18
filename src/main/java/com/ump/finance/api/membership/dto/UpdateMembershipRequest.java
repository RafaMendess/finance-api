package com.ump.finance.api.membership.dto;

import com.ump.finance.api.membership.entity.Role;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Novo papel de um membro na organização")
public record UpdateMembershipRequest(
        @Schema(description = "Papel atualizado", example = "ADMIN", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull Role role
) {
}
