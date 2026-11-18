package com.ump.finance.api.member.controller;

import com.ump.finance.api.common.security.ActiveOrganizationId;
import com.ump.finance.api.member.dto.MemberRequest;
import com.ump.finance.api.member.dto.MemberRequestFilter;
import com.ump.finance.api.member.dto.MemberResponse;
import com.ump.finance.api.member.dto.UpdateMemberRequest;
import com.ump.finance.api.member.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Membros")
@SecurityRequirement(name = "bearerAuth")
public class MemberController {
    private final MemberService memberService;

    @GetMapping
    @Operation(summary = "Listar membros")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<List<MemberResponse>> listAllMembers(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId,
            @ParameterObject MemberRequestFilter filter
    ) {
        return ResponseEntity.ok(memberService.listAllMembers(organizationId, filter));
    }

    @PostMapping
    @Operation(summary = "Criar membro")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MemberResponse> createMember(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId,
            @RequestBody @Valid MemberRequest dto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.createMember(organizationId, dto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar membro")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MemberResponse> getMemberById(
            @PathVariable UUID id,
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId
    ) {
        return ResponseEntity.ok(memberService.getMemberById(id, organizationId));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Atualizar membro")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MemberResponse> updateMember(
            @PathVariable UUID id,
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId,
            @RequestBody @Valid UpdateMemberRequest dto
    ) {
        return ResponseEntity.ok(memberService.updateMember(id, organizationId, dto));
    }

    @PatchMapping("/{id}/activate")
    @Operation(summary = "Ativar membro")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MemberResponse> activateMember(
            @PathVariable UUID id,
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId
    ) {
        return ResponseEntity.ok(memberService.activateMember(id, organizationId));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover membro")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<Void> deleteMember(
            @PathVariable UUID id,
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId
    ) {
        memberService.deleteMember(id, organizationId);
        return ResponseEntity.noContent().build();
    }
}
