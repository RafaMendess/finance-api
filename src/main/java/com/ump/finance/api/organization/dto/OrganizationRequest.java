package com.ump.finance.api.organization.dto;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados para criação de uma organização")
public record OrganizationRequest(
        @Schema(description = "Nome da organização", example = "Minha Empresa", requiredMode = Schema.RequiredMode.REQUIRED) @Length(max = 255) @NotBlank String name,
        @Schema(description = "Tipo da organização", example = "LTDA", requiredMode = Schema.RequiredMode.REQUIRED) @Length(max = 50) @NotBlank String type) {

}
