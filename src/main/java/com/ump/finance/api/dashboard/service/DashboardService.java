package com.ump.finance.api.dashboard.service;

import com.ump.finance.api.dashboard.dto.*;
import com.ump.finance.api.member.repository.MemberRepository;
import com.ump.finance.api.orgConfig.entity.OrganizationConfig;
import com.ump.finance.api.orgConfig.repository.OrganizationConfigRepository;
import com.ump.finance.api.payment.repository.MonthlyPaymentRepository;
import com.ump.finance.api.transaction.entity.TransactionType;
import com.ump.finance.api.transaction.repository.FinancialTransactionRepository;
import com.ump.finance.api.transaction.repository.projection.CashFlowProjection;
import com.ump.finance.api.transaction.repository.projection.FinanceSummaryProjection;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
@RequiredArgsConstructor
public class DashboardService {
    private final OrganizationConfigRepository organizationConfigRepository;
    private final FinancialTransactionRepository financialTransactionRepository;
    private final MonthlyPaymentRepository monthlyPaymentRepository;
    private final MemberRepository memberRepository;

    @Transactional(readOnly = true)
    public FinanceSummaryResponse getSummary(
            UUID organizationId,
            FinanceSummaryFilter filter
    ) {
        YearMonth yearMonth = YearMonth.of(
                filter.year(),
                filter.month()
        );

        LocalDate monthStart = yearMonth.atDay(1);
        LocalDate monthEnd = yearMonth.atEndOfMonth();

        LocalDate yearStart = LocalDate.of(filter.year(), 1, 1);
        LocalDate yearEnd = LocalDate.of(filter.year(), 12, 31);

        BigDecimal initialBalance = organizationConfigRepository
                .findByOrganizationIdAndYear(
                        organizationId,
                        filter.year()
                )
                .map(OrganizationConfig::getInitialBalance)
                .orElse(BigDecimal.ZERO);

        FinanceSummaryProjection summary =
                financialTransactionRepository.getSummary(
                        organizationId,
                        monthStart,
                        monthEnd,
                        yearStart,
                        yearEnd
                );

        BigDecimal balance = initialBalance
                .add(summary.getYearlyIncome())
                .subtract(summary.getYearlyExpense());

        return new FinanceSummaryResponse(
                initialBalance,
                summary.getMonthlyIncome(),
                summary.getMonthlyExpense(),
                balance
        );
    }

    public List<CategorySummaryResponse> getCategoriesSummary(UUID activeOrganizationId, CategoriesSummaryFilter filter) {
        YearMonth yearMonth = YearMonth.of(filter.year(),
                filter.month());
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        return financialTransactionRepository.getCategorySummary(activeOrganizationId, filter.type(),startDate,endDate);
    }

    @Transactional(readOnly = true)
    public List<CashFlowResponse> getCashFlow(
            UUID organizationId,
            Integer year
    ) {
        LocalDate startDate = LocalDate.of(year, 1, 1);
        LocalDate endDate = LocalDate.of(year, 12, 31);

        List<CashFlowProjection> projections =
                financialTransactionRepository.getCashFlow(
                        organizationId,
                        startDate,
                        endDate
                );

        Map<Integer, CashFlowProjection> flowByMonth =
                projections.stream()
                        .collect(Collectors.toMap(
                                CashFlowProjection::getMonth,
                                Function.identity()
                        ));

        return IntStream.rangeClosed(1, 12)
                .mapToObj(month -> {
                    CashFlowProjection flow = flowByMonth.get(month);

                    if (flow == null) {
                        return new CashFlowResponse(
                                month,
                                BigDecimal.ZERO,
                                BigDecimal.ZERO
                        );
                    }

                    return new CashFlowResponse(
                            month,
                            flow.getIncome(),
                            flow.getExpense()
                    );
                })
                .toList();
    }

    @Transactional(readOnly = true)
    public MonthlyPaymentSummaryResponse getMonthlyPaymentSummary(
            UUID activeOrganizationId,
            MonthlyPaymentFilter filter) {
        
        BigDecimal expected = memberRepository.sumExpectedMonthlyFees(activeOrganizationId);
        BigDecimal paid = monthlyPaymentRepository
                .sumPaidAmountByPeriod(activeOrganizationId, filter.year(), filter.month());
        BigDecimal pending = expected.subtract(paid).max(BigDecimal.ZERO);

        long active = memberRepository.countByOrganizationIdAndActiveTrue(activeOrganizationId);
        long pendingCount = memberRepository
                .countPendingMembersByPeriod(activeOrganizationId, filter.year(), filter.month());

        return new MonthlyPaymentSummaryResponse(
                expected, paid, pending, active - pendingCount, pendingCount);
    }

    @Transactional(readOnly = true)
    public List<MonthlyPaymentPendingResponse> getMonthlyPaymentPending(
            UUID activeOrganizationId,
            MonthlyPaymentPendingFilter filter) {

        return memberRepository.
                findPendingMembersByPeriod(
                        activeOrganizationId,
                        filter.year(),
                        filter.month());
    }
}
