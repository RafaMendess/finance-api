package com.ump.finance.api.orgConfig.controller;

import com.ump.finance.api.common.security.ActiveOrganizationId;
import com.ump.finance.api.orgConfig.dto.OrganizationConfigRequest;
import com.ump.finance.api.orgConfig.dto.OrganizationConfigResponse;
import com.ump.finance.api.orgConfig.service.OrganizationConfigService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/organization-configs")
@RequiredArgsConstructor
public class OrganizationConfigController {

    private final OrganizationConfigService organizationConfigService;

    @PostMapping
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<OrganizationConfigResponse> create(
            @ActiveOrganizationId UUID organizationId,
            @RequestBody @Valid OrganizationConfigRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(organizationConfigService.create(organizationId, request));
    }

    @GetMapping
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<List<OrganizationConfigResponse>> findAll(
            @ActiveOrganizationId UUID organizationId) {
        return ResponseEntity.ok(organizationConfigService.findAll(organizationId));
    }

    @GetMapping("/year/{year}")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<OrganizationConfigResponse> findByYear(
            @ActiveOrganizationId UUID organizationId,
            @PathVariable Integer year) {
        return ResponseEntity.ok(organizationConfigService.findByYear(organizationId, year));
    }
}
