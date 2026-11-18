package com.ump.finance.api.orgConfig.controller;

import com.ump.finance.api.common.security.ActiveOrganizationId;
import com.ump.finance.api.orgConfig.dto.OrganizationConfigRequest;
import com.ump.finance.api.orgConfig.dto.OrganizationConfigResponse;
import com.ump.finance.api.orgConfig.service.OrganizationConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Configurações")
@SecurityRequirement(name = "bearerAuth")
public class OrganizationConfigController {

    private final OrganizationConfigService organizationConfigService;

    @PostMapping
    @Operation(summary = "Criar configuração anual")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<OrganizationConfigResponse> create(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId,
            @RequestBody @Valid OrganizationConfigRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(organizationConfigService.create(organizationId, request));
    }

    @GetMapping
    @Operation(summary = "Listar configurações anuais")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<List<OrganizationConfigResponse>> findAll(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId) {
        return ResponseEntity.ok(organizationConfigService.findAll(organizationId));
    }

    @GetMapping("/year/{year}")
    @Operation(summary = "Consultar configuração por ano")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<OrganizationConfigResponse> findByYear(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId,
            @PathVariable Integer year) {
        return ResponseEntity.ok(organizationConfigService.findByYear(organizationId, year));
    }
}
