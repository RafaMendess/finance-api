package com.ump.finance.api.dashboard.controller;

import com.ump.finance.api.common.security.ActiveOrganizationId;
import com.ump.finance.api.dashboard.dto.*;
import com.ump.finance.api.dashboard.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
@Tag(name = "Dashboard")
@SecurityRequirement(name = "bearerAuth")
public class DashboardController {
    private final DashboardService dashboardService;

    @GetMapping("/summary")
        @Operation(summary = "Resumo financeiro")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<FinanceSummaryResponse> getSummary(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId,
            @Valid @ParameterObject FinanceSummaryFilter filter
            ){
        return ResponseEntity.ok(dashboardService.getSummary(activeOrganizationId, filter));
    }

    @GetMapping("/categories-summary")
        @Operation(summary = "Resumo por categoria")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<List<CategorySummaryResponse>> getCategoriesSummary(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId,
            @Valid @ParameterObject CategoriesSummaryFilter filter
    ){
        return ResponseEntity.ok(dashboardService.getCategoriesSummary(activeOrganizationId, filter));
    }

    @GetMapping("/cash-flow")
        @Operation(summary = "Fluxo de caixa anual")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<List<CashFlowResponse>> getCashFlow(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId,
            @RequestParam @NotNull @Min(2000) Integer year
    ){
        return ResponseEntity.ok(dashboardService.getCashFlow(activeOrganizationId, year));
    }
    @GetMapping("/monthly-payments-summary")
        @Operation(summary = "Resumo de pagamentos mensais")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<MonthlyPaymentSummaryResponse>
    getMonthlyPaymentSummary(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId,
            @Valid @ParameterObject MonthlyPaymentFilter filter
    ){
        return ResponseEntity.ok(
                this.dashboardService.
                        getMonthlyPaymentSummary(activeOrganizationId, filter));
}

    @GetMapping("/monthly-payments-pending")
        @Operation(summary = "Pagamentos mensais pendentes")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<List<MonthlyPaymentPendingResponse>>
    getMonthlyPaymentPending(
            @Parameter(description = "Identificador da organização ativa", required = true, example = "00000000-0000-0000-0000-000000000001") @ActiveOrganizationId UUID activeOrganizationId,
            @Valid @ParameterObject MonthlyPaymentPendingFilter filter
    ){
        return ResponseEntity.ok(
                this.dashboardService.
                        getMonthlyPaymentPending(activeOrganizationId, filter));
}

}
