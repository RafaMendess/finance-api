package com.ump.finance.api.membership.controller;

import com.ump.finance.api.common.security.ActiveOrganizationId;
import com.ump.finance.api.membership.dto.InviteMemberRequest;
import com.ump.finance.api.membership.dto.MembershipResponse;
import com.ump.finance.api.membership.dto.UpdateMemberRequest;
import com.ump.finance.api.membership.service.MembershipService;
import com.ump.finance.api.user.entity.User;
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
@RequestMapping("/membership")
@RequiredArgsConstructor
public class MembershipController {
    private final MembershipService membershipService;

    @GetMapping
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<List<MembershipResponse>> listAllMembership
            (@ActiveOrganizationId UUID organizationId
            ){
        return ResponseEntity.ok(
                this.membershipService.
                        listAllMembershipByOrganization(organizationId));
    }

    @PostMapping
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MembershipResponse> inviteMembership(
            @ActiveOrganizationId UUID organizationId,
            @RequestBody @Valid InviteMemberRequest dto
            ){
        return ResponseEntity.status(HttpStatus.CREATED).
                body(this.membershipService.inviteMembership(organizationId,dto));
    }

    @PatchMapping("/{id}/role")
    @PreAuthorize("@tenantSecurity.hasRole('OWNER')")
    public ResponseEntity<MembershipResponse> updateMembership(
            @PathVariable UUID id,
            @ActiveOrganizationId UUID organizationId,
            @RequestBody @Valid UpdateMemberRequest dto){
        return ResponseEntity.ok(this.membershipService.updateMembership(organizationId,id,dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<Void> removeMembership(
            @PathVariable UUID id,
            @ActiveOrganizationId UUID organizationId,
            @AuthenticationPrincipal User currentUser){
        this.membershipService.removeMembership(organizationId, id, currentUser.getId());
        return ResponseEntity.noContent().build();
    }


}
