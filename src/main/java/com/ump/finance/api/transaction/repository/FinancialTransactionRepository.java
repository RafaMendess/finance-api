package com.ump.finance.api.transaction.repository;

import com.ump.finance.api.dashboard.dto.CategorySummaryResponse;
import com.ump.finance.api.transaction.entity.FinancialTransaction;
import com.ump.finance.api.transaction.entity.TransactionType;
import com.ump.finance.api.transaction.repository.projection.CashFlowProjection;
import com.ump.finance.api.transaction.repository.projection.FinanceSummaryProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FinancialTransactionRepository extends JpaRepository<FinancialTransaction, UUID> {

    boolean existsByMonthlyPaymentId(UUID monthlyPaymentId);

    @Query("SELECT f FROM FinancialTransaction f WHERE f.organization.id = :organizationId " +
            "AND (:type IS NULL OR f.type = :type) " +
            "AND (:category IS NULL OR LOWER(f.category) LIKE LOWER(CONCAT('%', :category, '%'))) " +
            "AND (CAST(:startDate AS date) IS NULL OR f.transactionDate >= :startDate) " +
            "AND (CAST(:endDate AS date) IS NULL OR f.transactionDate <= :endDate) " +
            "AND (:isMonthly IS NULL " +
            "     OR (:isMonthly = true AND f.monthlyPayment IS NOT NULL) " +
            "     OR (:isMonthly = false AND f.monthlyPayment IS NULL))")
    Page<FinancialTransaction> findByOrganizationWithFilters(
            @Param("organizationId") UUID organizationId,
            @Param("type") TransactionType type,
            @Param("category") String category,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("isMonthly") Boolean isMonthlyPayment,
            Pageable pageable
    );
    Optional<FinancialTransaction> findByIdAndOrganizationId(UUID id, UUID activeOrganizationId);

    Optional<FinancialTransaction> findByMonthlyPaymentId(UUID id);

    void deleteByMonthlyPaymentId(UUID id);

    @Query(value = """
        SELECT
            COALESCE(SUM(
                CASE
                    WHEN type = 'INCOME'
                     AND transaction_date BETWEEN :monthStart AND :monthEnd
                    THEN value
                    ELSE 0
                END
            ), 0) AS monthlyIncome,

            COALESCE(SUM(
                CASE
                    WHEN type = 'EXPENSE'
                     AND transaction_date BETWEEN :monthStart AND :monthEnd
                    THEN value
                    ELSE 0
                END
            ), 0) AS monthlyExpense,

            COALESCE(SUM(
                CASE
                    WHEN type = 'INCOME'
                     AND transaction_date BETWEEN :yearStart AND :yearEnd
                    THEN value
                    ELSE 0
                END
            ), 0) AS yearlyIncome,

            COALESCE(SUM(
                CASE
                    WHEN type = 'EXPENSE'
                     AND transaction_date BETWEEN :yearStart AND :yearEnd
                    THEN value
                    ELSE 0
                END
            ), 0) AS yearlyExpense

        FROM financial_transactions
        WHERE organization_id = :organizationId
          AND transaction_date BETWEEN :yearStart AND :yearEnd
        """, nativeQuery = true)
    FinanceSummaryProjection getSummary(
            UUID organizationId,
            LocalDate monthStart,
            LocalDate monthEnd,
            LocalDate yearStart,
            LocalDate yearEnd
    );


    @Query("SELECT new com.ump.finance.api.dashboard.dto.CategorySummaryResponse(f.category, SUM(f.value)) " +
            "FROM FinancialTransaction f " +
            "WHERE f.organization.id = :organizationId " +
            "AND f.type = :type " +
            "AND f.transactionDate >= :startDate " +
            "AND f.transactionDate <= :endDate " +
            "GROUP BY f.category " +
            "ORDER BY SUM(f.value) DESC")
    List<CategorySummaryResponse> getCategorySummary(
            @Param("organizationId") UUID organizationId,
            @Param("type") TransactionType type,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query(value = """
    SELECT
        EXTRACT(MONTH FROM transaction_date)::INTEGER AS month,

        COALESCE(
            SUM(
                CASE
                    WHEN type = 'INCOME' THEN value
                    ELSE 0
                END
            ),
            0
        ) AS income,

        COALESCE(
            SUM(
                CASE
                    WHEN type = 'EXPENSE' THEN value
                    ELSE 0
                END
            ),
            0
        ) AS expense

    FROM financial_transactions 
    WHERE organization_id = :organizationId
      AND transaction_date BETWEEN :startDate AND :endDate

    GROUP BY EXTRACT(MONTH FROM transaction_date)
    ORDER BY month
    """, nativeQuery = true)
    List<CashFlowProjection> getCashFlow(
            @Param("organizationId") UUID organizationId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );
}
