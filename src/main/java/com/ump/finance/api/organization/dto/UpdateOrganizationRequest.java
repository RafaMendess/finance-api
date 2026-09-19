package com.ump.finance.api.organization.dto;

import org.hibernate.validator.constraints.Length;

public record UpdateOrganizationRequest(
        @Length(max = 255)
        String name,
        @Length(max = 50)
        String type
) {
}
