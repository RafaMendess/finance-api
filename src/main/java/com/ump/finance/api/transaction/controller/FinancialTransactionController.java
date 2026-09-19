package com.ump.finance.api.transaction.controller;

import com.ump.finance.api.common.security.ActiveOrganizationId;
import com.ump.finance.api.transaction.dto.FinancialTransactionRequest;
import com.ump.finance.api.transaction.dto.FinancialTransactionResponse;
import com.ump.finance.api.transaction.dto.TransactionFilter;
import com.ump.finance.api.transaction.dto.UpdateFinancialTransactionRequest;
import com.ump.finance.api.transaction.entity.FinancialTransaction;
import com.ump.finance.api.transaction.service.FinancialTransactionService;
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
public class FinancialTransactionController {
    private final FinancialTransactionService financialTransactionService;

    @PostMapping
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<FinancialTransactionResponse> create(
            @ActiveOrganizationId UUID activeOrganizationId,
            @AuthenticationPrincipal UUID currentUserId,
            @RequestBody @Valid FinancialTransactionRequest dto
            ){
        return ResponseEntity.status(HttpStatus.CREATED).
                body(this.financialTransactionService.
                        create(activeOrganizationId,currentUserId,dto));
    }

    @GetMapping
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<Page<FinancialTransactionResponse>> getAll(
            @ActiveOrganizationId UUID activeOrganizationId,
            @Valid @ParameterObject TransactionFilter filter,
            @ParameterObject
            @PageableDefault(size = 20, sort = "transactionDate",
                    direction = Sort.Direction.ASC)Pageable pageable
            ){
        return ResponseEntity.ok(this.financialTransactionService.getAll(
                activeOrganizationId, filter, pageable));
    }

    @GetMapping("/{id}")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<FinancialTransactionResponse> getById(@PathVariable UUID id, @ActiveOrganizationId UUID activeOrganizationId){
        return ResponseEntity.ok(this.financialTransactionService.getById(activeOrganizationId,id));
    }

    @PatchMapping("/{id}")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIB')")
    public ResponseEntity<FinancialTransactionResponse> update(
            @ActiveOrganizationId UUID activeOrganizationId,
            @PathVariable UUID id,
            @RequestBody @Valid UpdateFinancialTransactionRequest dto
            ){
        return ResponseEntity.status(201).body(this.financialTransactionService.update(activeOrganizationId,id,dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<Void>  delete(@PathVariable UUID id, @ActiveOrganizationId UUID activeOrganizationId){
        this.financialTransactionService.delete(activeOrganizationId,id);
        return ResponseEntity.noContent().build();
    }
}
