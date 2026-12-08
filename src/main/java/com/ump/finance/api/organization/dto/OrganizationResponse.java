package com.ump.finance.api.organization.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.ump.finance.api.membership.entity.Role;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Organização cadastrada")
public record OrganizationResponse(UUID id, 
    String name, 
    String type,
    String role,
    boolean active, 
    LocalDateTime createdAt) {

}
