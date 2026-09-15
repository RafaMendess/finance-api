package com.ump.finance.api.organization.dto;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotBlank;

public record OrganizationRequest(
        @Length(max = 255) @NotBlank String name,
        @Length(max = 50) @NotBlank String type) {

}
