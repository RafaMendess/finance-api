package com.ump.finance.api.payment.repository;

import com.ump.finance.api.payment.entity.MonthlyPayment;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MonthlyPaymentRepository extends JpaRepository<MonthlyPayment, UUID> {
    boolean existsByMemberIdAndMonthAndYear(UUID memberId, Integer month, Integer year);
    List<MonthlyPayment> findByMonthAndYear(Integer month, Integer year);
    List<MonthlyPayment> findByMemberId(UUID memberId);
    @Query("SELECT mp FROM MonthlyPayment mp WHERE mp.member.organization.id = :organizationId " +
            "AND (:year IS NULL OR mp.year = :year) " +
            "AND (:month IS NULL OR mp.month = :month)")
    Page<MonthlyPayment> findByOrganizationIdWithFilters(
            @Param("organizationId") UUID organizationId,
            @Param("year") Integer year,
            @Param("month") Integer month,
            Pageable pageable
    );
    @Query("SELECT mp FROM MonthlyPayment mp WHERE mp.member.id = :memberId " +
            "AND mp.member.organization.id = :organizationId " +
            "AND (:year IS NULL OR mp.year = :year) " +
            "AND (:month IS NULL OR mp.month = :month)")
    Page<MonthlyPayment> findByMemberIdWithFilters(
            @Param("memberId") UUID memberId,
            @Param("organizationId") UUID organizationId,
            @Param("year") Integer year,
            @Param("month") Integer month,
            Pageable pageable
    );

    @Query("SELECT mp FROM MonthlyPayment mp WHERE mp.id = :id AND mp.member.organization.id = :activeOrganizationId")
    Optional<MonthlyPayment> findByIdAndOrganization(@Param("id")UUID id,@Param("activeOrganizationId") UUID activeOrganizationId);

    @Query("SELECT COALESCE(SUM(mp.value), 0) FROM MonthlyPayment mp " +
            "WHERE mp.member.organization.id = :organizationId " +
            "AND mp.year = :year " +
            "AND mp.month = :month")
    BigDecimal sumPaidAmountByPeriod(
            @Param("organizationId") UUID organizationId,
            @Param("year") int year,
            @Param("month") int month
    );
}
