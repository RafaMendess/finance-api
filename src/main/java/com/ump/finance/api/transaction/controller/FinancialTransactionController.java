package com.ump.finance.api.transaction.controller;

import com.ump.finance.api.common.security.ActiveOrganizationId;
import com.ump.finance.api.transaction.dto.FinancialTransactionRequest;
import com.ump.finance.api.transaction.dto.FinancialTransactionResponse;
import com.ump.finance.api.transaction.dto.TransactionFilter;
import com.ump.finance.api.transaction.dto.UpdateFinancialTransactionRequest;
import com.ump.finance.api.transaction.service.FinancialTransactionService;
import com.ump.finance.api.user.entity.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/financial-transactions")
@RequiredArgsConstructor
@Tag(name = "Transações financeiras")
@SecurityRequirement(name = "bearerAuth")
public class FinancialTransactionController {
    private final FinancialTransactionService financialTransactionService;

    @PostMapping
    @Operation(summary = "Criar transação financeira")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<FinancialTransactionResponse> create(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId,
            @AuthenticationPrincipal User currentUser,
            @RequestBody @Valid FinancialTransactionRequest dto
            ){
        return ResponseEntity.status(HttpStatus.CREATED).
                body(this.financialTransactionService.
                        create(activeOrganizationId,currentUser.getId(),dto));
    }

    @GetMapping
    @Operation(summary = "Listar transações financeiras")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<Page<FinancialTransactionResponse>> getAll(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId,
            @Valid @ParameterObject TransactionFilter filter,
            @ParameterObject
            @PageableDefault(size = 20, sort = "transactionDate",
                    direction = Sort.Direction.ASC)Pageable pageable
            ){
        return ResponseEntity.ok(this.financialTransactionService.getAll(
                activeOrganizationId, filter, pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar transação financeira")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<FinancialTransactionResponse> getById(@PathVariable UUID id, @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId){
        return ResponseEntity.ok(this.financialTransactionService.getById(activeOrganizationId,id));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Atualizar transação financeira")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<FinancialTransactionResponse> update(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId,
            @PathVariable UUID id,
            @RequestBody @Valid UpdateFinancialTransactionRequest dto
            ){
        return ResponseEntity.status(201).body(this.financialTransactionService.update(activeOrganizationId,id,dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir transação financeira")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<Void>  delete(@PathVariable UUID id, @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId){
        this.financialTransactionService.delete(activeOrganizationId,id);
        return ResponseEntity.noContent().build();
    }
}
