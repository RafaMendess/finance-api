package com.ump.finance.api.orgConfig.mapper;

import com.ump.finance.api.orgConfig.dto.OrganizationConfigRequest;
import com.ump.finance.api.orgConfig.dto.OrganizationConfigResponse;
import com.ump.finance.api.orgConfig.entity.OrganizationConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper( componentModel = "spring")
public interface OrganizationConfigMapper {
    @Mapping(target="organizationId", source = "organization.id")
    OrganizationConfigResponse toResponse(OrganizationConfig organizationConfig);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "organization", ignore = true)
    @Mapping(target ="createdAt", ignore = true)
    OrganizationConfig toEntity(OrganizationConfigRequest organizationConfigRequest);
}
