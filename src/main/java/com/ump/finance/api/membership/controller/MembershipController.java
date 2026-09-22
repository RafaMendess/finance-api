package com.ump.finance.api.membership.controller;

import com.ump.finance.api.common.security.ActiveOrganizationId;
import com.ump.finance.api.membership.dto.InviteMemberRequest;
import com.ump.finance.api.membership.dto.MembershipResponse;
import com.ump.finance.api.membership.dto.UpdateMembershipRequest;
import com.ump.finance.api.membership.service.MembershipService;
import com.ump.finance.api.user.entity.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/memberships")
@RequiredArgsConstructor
@Tag(name = "Memberships")
@SecurityRequirement(name = "bearerAuth")
public class MembershipController {
    private final MembershipService membershipService;

    @GetMapping
    @Operation(summary = "Listar memberships")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<List<MembershipResponse>> listAllMembership(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId
    ) {
        return ResponseEntity.ok(membershipService.listAllMembershipByOrganization(organizationId));
    }

    @PostMapping
    @Operation(summary = "Convidar membro")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MembershipResponse> inviteMembership(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId,
            @RequestBody @Valid InviteMemberRequest dto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(membershipService.inviteMembership(organizationId, dto));
    }

    @PatchMapping("/{id}/role")
    @Operation(summary = "Alterar papel do membro")
    @PreAuthorize("@tenantSecurity.hasRole('OWNER')")
    public ResponseEntity<MembershipResponse> updateMembership(
            @PathVariable UUID id,
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId,
            @RequestBody @Valid UpdateMembershipRequest dto
    ) {
        return ResponseEntity.ok(membershipService.updateMembership(organizationId, id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover membership")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<Void> removeMembership(
            @PathVariable UUID id,
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId,
            @AuthenticationPrincipal User currentUser
    ) {
        membershipService.removeMembership(organizationId, id, currentUser.getId());
        return ResponseEntity.noContent().build();
    }
}
