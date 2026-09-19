package com.ump.finance.api.transaction.repository;

import com.ump.finance.api.transaction.entity.FinancialTransaction;
import com.ump.finance.api.transaction.entity.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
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
}
