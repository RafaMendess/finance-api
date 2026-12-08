package com.ump.finance.api.organization.controller;

import java.util.List;
import java.util.UUID;

import com.ump.finance.api.organization.dto.MyOrganizationResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ump.finance.api.organization.dto.OrganizationRequest;
import com.ump.finance.api.organization.dto.OrganizationResponse;
import com.ump.finance.api.organization.dto.UpdateOrganizationRequest;
import com.ump.finance.api.organization.service.OrganizationService;
import com.ump.finance.api.user.entity.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/organizations")
@RequiredArgsConstructor 
@Tag(name = "Organizações")
@SecurityRequirement(name = "bearerAuth")
public class OrganizationController {

    private final OrganizationService organizationService;

    @PostMapping
    @Operation(summary = "Criar organização")
    public ResponseEntity<OrganizationResponse> create(
            @RequestBody @Valid OrganizationRequest request,
            @AuthenticationPrincipal User currentUser) {
        
        var response = organizationService.create(request, currentUser.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/me")
    @Operation(summary = "Listar minhas organizações")
    public ResponseEntity<List<MyOrganizationResponse>> getMyOrganizations(
            @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(organizationService.getAllByUserId(currentUser.getId()));
    }


    @GetMapping("/{id}")
    @Operation(summary = "Consultar organização")
    @PreAuthorize("@tenantSecurity.hasRole(#id, 'MEMBER')")
    public ResponseEntity<OrganizationResponse> getById(@PathVariable UUID id) {
        var response = organizationService.getById(id);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Atualizar organização")
    @PreAuthorize("@tenantSecurity.hasRole(#id, 'ADMIN')")
    public ResponseEntity<OrganizationResponse> update(
            @PathVariable UUID id,
            @RequestBody @Valid UpdateOrganizationRequest request,
            @AuthenticationPrincipal User currentUser) {
        
        var response = organizationService.updateOrganization(id, currentUser.getId(), request);
        return ResponseEntity.ok(response);
    }
}
