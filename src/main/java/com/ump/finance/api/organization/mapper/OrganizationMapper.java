package com.ump.finance.api.organization.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.ump.finance.api.organization.dto.OrganizationRequest;
import com.ump.finance.api.organization.dto.OrganizationResponse;
import com.ump.finance.api.organization.entity.Organization;

@Mapper(componentModel = "spring")
public interface OrganizationMapper {
    OrganizationResponse toResponse(Organization organization);

    @Mapping(target = "active", ignore = true)
    @Mapping (target ="id", ignore = true)
    @Mapping (target = "createdAt", ignore = true)
    Organization toEntity(OrganizationRequest dto);
}
