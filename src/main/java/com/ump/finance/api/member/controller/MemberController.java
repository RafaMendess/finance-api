package com.ump.finance.api.member.controller;

import com.ump.finance.api.common.security.ActiveOrganizationId;
import com.ump.finance.api.member.dto.MemberRequest;
import com.ump.finance.api.member.dto.MemberRequestFilter;
import com.ump.finance.api.member.dto.MemberResponse;
import com.ump.finance.api.member.dto.UpdateMemberRequest;
import com.ump.finance.api.member.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @GetMapping
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<List<MemberResponse>> listAllMembers(
            @ActiveOrganizationId UUID organizationId,
            @ParameterObject MemberRequestFilter filter
    ) {
        return ResponseEntity.ok(memberService.listAllMembers(organizationId, filter));
    }

    @PostMapping
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MemberResponse> createMember(
            @ActiveOrganizationId UUID organizationId,
            @RequestBody @Valid MemberRequest dto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.createMember(organizationId, dto));
    }

    @GetMapping("/{id}")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MemberResponse> getMemberById(
            @PathVariable UUID id,
            @ActiveOrganizationId UUID organizationId
    ) {
        return ResponseEntity.ok(memberService.getMemberById(id, organizationId));
    }

    @PatchMapping("/{id}")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MemberResponse> updateMember(
            @PathVariable UUID id,
            @ActiveOrganizationId UUID organizationId,
            @RequestBody @Valid UpdateMemberRequest dto
    ) {
        return ResponseEntity.ok(memberService.updateMember(id, organizationId, dto));
    }

    @PatchMapping("/{id}/activate")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MemberResponse> activateMember(
            @PathVariable UUID id,
            @ActiveOrganizationId UUID organizationId
    ) {
        return ResponseEntity.ok(memberService.activateMember(id, organizationId));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<Void> deleteMember(
            @PathVariable UUID id,
            @ActiveOrganizationId UUID organizationId
    ) {
        memberService.deleteMember(id, organizationId);
        return ResponseEntity.noContent().build();
    }
}
