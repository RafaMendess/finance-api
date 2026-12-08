package com.ump.finance.api.payment.controller;

import com.ump.finance.api.common.security.ActiveOrganizationId;
import com.ump.finance.api.payment.dto.MonthlyPaymentRequest;
import com.ump.finance.api.payment.dto.MonthlyPaymentResponse;
import com.ump.finance.api.payment.dto.PaymentFilter;
import com.ump.finance.api.payment.dto.UpdateMonthlyPaymentRequest;
import com.ump.finance.api.payment.service.MonthlyPaymentService;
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
@RequestMapping("/monthly-payments")
@RequiredArgsConstructor
@Tag(name = "Pagamentos mensais")
@SecurityRequirement(name = "bearerAuth")
public class MonthlyPaymentController {
    private final MonthlyPaymentService monthlyPaymentService;

    @PostMapping
        @Operation(summary = "Criar pagamento mensal")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MonthlyPaymentResponse> create(
            @AuthenticationPrincipal User currentUser,
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId,
            @RequestBody @Valid MonthlyPaymentRequest dto
    ){
        return ResponseEntity.status(HttpStatus.CREATED).
                body(this.monthlyPaymentService.create(currentUser.getId(), activeOrganizationId, dto));
    }

    @GetMapping
        @Operation(summary = "Listar pagamentos mensais")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<Page<MonthlyPaymentResponse>> getAll(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID organizationId,
            @ParameterObject PaymentFilter filter,
            @ParameterObject @PageableDefault(size= 20, sort= "paymentDate", direction = Sort.Direction.ASC) Pageable pageable
            ){
            return ResponseEntity.ok(this.monthlyPaymentService.getAll(organizationId,filter,pageable));
    }
    @DeleteMapping("/{id}")
        @Operation(summary = "Excluir pagamento mensal")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id, @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId){
        this.monthlyPaymentService.delete(id, activeOrganizationId);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{id}")
        @Operation(summary = "Atualizar pagamento mensal")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<MonthlyPaymentResponse> update(
            @PathVariable UUID id,
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId,
            @RequestBody @Valid UpdateMonthlyPaymentRequest dto
    ){
        return ResponseEntity.ok(this.monthlyPaymentService.update(id, activeOrganizationId, dto));
    }

    @GetMapping("/members/{memberId}")
        @Operation(summary = "Listar pagamentos de um membro")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<Page<MonthlyPaymentResponse>> getByMemberId(
            @PathVariable UUID memberId,
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId,
            @ParameterObject PaymentFilter filter,
            @ParameterObject @PageableDefault(size= 20, sort= "paymentDate", direction = Sort.Direction.ASC) Pageable pageable
            ){
            return ResponseEntity.ok(this.monthlyPaymentService.getByMemberId(memberId,activeOrganizationId,filter,pageable));
    }
}
