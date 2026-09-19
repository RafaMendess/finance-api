package com.ump.finance.api.organization.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record OrganizationResponse(UUID id, 
    String name, 
    String type, 
    boolean active, 
    LocalDateTime createdAt) {

}
