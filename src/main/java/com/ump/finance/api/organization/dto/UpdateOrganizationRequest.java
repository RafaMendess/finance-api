package com.ump.finance.api.organization.dto;

import org.hibernate.validator.constraints.Length;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Campos opcionais para atualização da organização")
public record UpdateOrganizationRequest(
        @Schema(description = "Novo nome da organização", example = "Minha Empresa Ltda") @Length(max = 255)
        String name,
        @Schema(description = "Novo tipo da organização", example = "LTDA") @Length(max = 50)
        String type
) {
}
