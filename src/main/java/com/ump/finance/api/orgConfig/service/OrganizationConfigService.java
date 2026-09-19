package com.ump.finance.api.orgConfig.service;

import com.ump.finance.api.common.exceptions.ConflictException;
import com.ump.finance.api.common.exceptions.NotFoundException;
import com.ump.finance.api.orgConfig.dto.OrganizationConfigRequest;
import com.ump.finance.api.orgConfig.dto.OrganizationConfigResponse;
import com.ump.finance.api.orgConfig.mapper.OrganizationConfigMapper;
import com.ump.finance.api.orgConfig.repository.OrganizationConfigRepository;
import com.ump.finance.api.organization.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrganizationConfigService {
    private final OrganizationConfigRepository organizationConfigRepository;
    private final OrganizationRepository organizationRepository;
    private final OrganizationConfigMapper organizationConfigMapper;

    @Transactional
    public OrganizationConfigResponse create(UUID organizationId, OrganizationConfigRequest request) {
        var organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new NotFoundException("Organization not found"));

        if (organizationConfigRepository.existsByOrganizationIdAndYear(organizationId, request.year())) {
            throw new ConflictException("Organization config already exists for year " + request.year());
        }

        var orgConfig = organizationConfigMapper.toEntity(request);
        orgConfig.setOrganization(organization);

        var savedConfig = organizationConfigRepository.save(orgConfig);
        return organizationConfigMapper.toResponse(savedConfig);
    }

    @Transactional(readOnly = true)
    public List<OrganizationConfigResponse> findAll(UUID organizationId) {
        return organizationConfigRepository.findByOrganizationIdOrderByYearAsc(organizationId)
                .stream()
                .map(organizationConfigMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public OrganizationConfigResponse findByYear(UUID organizationId, Integer year) {
        var orgConfig = organizationConfigRepository.findByOrganizationIdAndYear(organizationId, year)
                .orElseThrow(() -> new NotFoundException("Organization config not found for year " + year));

        return organizationConfigMapper.toResponse(orgConfig);
    }


}
