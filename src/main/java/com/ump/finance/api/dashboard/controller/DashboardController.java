package com.ump.finance.api.dashboard.controller;

import com.ump.finance.api.common.security.ActiveOrganizationId;
import com.ump.finance.api.dashboard.dto.*;
import com.ump.finance.api.dashboard.service.DashboardService;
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
public class DashboardController {
    private final DashboardService dashboardService;

    @GetMapping("/summary")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<FinanceSummaryResponse> getSummary(
            @ActiveOrganizationId UUID activeOrganizationId,
            @Valid @ParameterObject FinanceSummaryFilter filter
            ){
        return ResponseEntity.ok(dashboardService.getSummary(activeOrganizationId, filter));
    }

    @GetMapping("/categories-summary")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<List<CategorySummaryResponse>> getCategoriesSummary(
            @ActiveOrganizationId UUID activeOrganizationId,
            @Valid @ParameterObject CategoriesSummaryFilter filter
    ){
        return ResponseEntity.ok(dashboardService.getCategoriesSummary(activeOrganizationId, filter));
    }

    @GetMapping("/cash-flow")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<List<CashFlowResponse>> getCashFlow(
            @ActiveOrganizationId UUID activeOrganizationId,
            @RequestParam @NotNull @Min(2000) Integer year
    ){
        return ResponseEntity.ok(dashboardService.getCashFlow(activeOrganizationId, year));
    }
    @GetMapping("/monthly-payments-summary")
    @PreAuthorize("@tenantSecurity.hasRole('MEMBER')")
    public ResponseEntity<MonthlyPaymentSummaryResponse>
    getMonthlyPaymentSummary(
            @ActiveOrganizationId UUID activeOrganizationId,
            @Valid @ParameterObject MonthlyPaymentFilter filter
    ){
        return ResponseEntity.ok(
                this.dashboardService.
                        getMonthlyPaymentSummary(activeOrganizationId, filter));
}

    @GetMapping("/monthly-payments-pending")
    @PreAuthorize("@tenantSecurity.hasRole('ADMIN')")
    public ResponseEntity<List<MonthlyPaymentPendingResponse>>
    getMonthlyPaymentPending(
            @ActiveOrganizationId UUID activeOrganizationId,
            @Valid @ParameterObject MonthlyPaymentPendingFilter filter
    ){
        return ResponseEntity.ok(
                this.dashboardService.
                        getMonthlyPaymentPending(activeOrganizationId, filter));
}

}
