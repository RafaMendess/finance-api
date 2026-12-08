package com.ump.finance.api.organization.dto;

import com.ump.finance.api.membership.entity.Role;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.UUID;

@Schema(description = "Organização do usuário com o papel dele nela")
public record MyOrganizationResponse(
        UUID id,
        String name,
        String type,
        boolean active,
        LocalDateTime createdAt,
        Role role
) {
    public static MyOrganizationResponse of(OrganizationResponse org, Role role) {
        return new MyOrganizationResponse(
                org.id(), org.name(), org.type(), org.active(), org.createdAt(), role);
    }
}