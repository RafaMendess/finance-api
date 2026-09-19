package com.ump.finance.api.payment.controller;

import com.ump.finance.api.common.security.ActiveOrganizationId;
import com.ump.finance.api.payment.dto.MonthlyPaymentRequest;
import com.ump.finance.api.payment.dto.MonthlyPaymentResponse;
import com.ump.finance.api.payment.dto.PaymentFilter;
import com.ump.finance.api.payment.dto.UpdateMonthlyPaymentRequest;
import com.ump.finance.api.payment.service.MonthlyPaymentService;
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

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/monthly-payments")
@RequiredArgsConstructor
public class MonthlyPaymentController {
    private final MonthlyPaymentService monthlyPaymentService;

    @PostMapping
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MonthlyPaymentResponse> create(
            @AuthenticationPrincipal UUID currentUserId,
            @ActiveOrganizationId UUID activeOrganizationId,
            @RequestBody @Valid MonthlyPaymentRequest dto
    ){
        return ResponseEntity.status(HttpStatus.CREATED).
                body(this.monthlyPaymentService.create(currentUserId, activeOrganizationId, dto));
    }

    @GetMapping
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<Page<MonthlyPaymentResponse>> getAll(
            @ActiveOrganizationId UUID organizationId,
            @ParameterObject PaymentFilter filter,
            @ParameterObject @PageableDefault(size= 20, sort= "paymentDate", direction = Sort.Direction.ASC) Pageable pageable
            ){
            return ResponseEntity.ok(this.monthlyPaymentService.getAll(organizationId,filter,pageable));
    }
    @DeleteMapping("/{id}")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id, @ActiveOrganizationId UUID activeOrganizationId){
        this.monthlyPaymentService.delete(id, activeOrganizationId);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{id}")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MonthlyPaymentResponse> update(
            @PathVariable UUID id,
            @ActiveOrganizationId UUID activeOrganizationId,
            @RequestBody @Valid UpdateMonthlyPaymentRequest dto
    ){
        return ResponseEntity.ok(this.monthlyPaymentService.update(id, activeOrganizationId, dto));
    }

    @GetMapping("/members/{memberId}")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<Page<MonthlyPaymentResponse>> getByMemberId(
            @PathVariable UUID memberId,
            @ActiveOrganizationId UUID activeOrganizationId,
            @ParameterObject PaymentFilter filter,
            @ParameterObject @PageableDefault(size= 20, sort= "paymentDate", direction = Sort.Direction.ASC) Pageable pageable
            ){
            return ResponseEntity.ok(this.monthlyPaymentService.getByMemberId(memberId,activeOrganizationId,filter,pageable));
    }
}
