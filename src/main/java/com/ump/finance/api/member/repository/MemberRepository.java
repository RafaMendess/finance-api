package com.ump.finance.api.member.repository;

import com.ump.finance.api.dashboard.dto.MonthlyPaymentPendingResponse;
import com.ump.finance.api.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MemberRepository extends JpaRepository<Member, UUID> {

    List<Member> findByActiveTrueAndOrganizationId(UUID organizationId);

    Optional<Member> findByIdAndOrganizationId(UUID id, UUID organizationId);

    Optional<Member> findByIdAndActiveTrueAndOrganizationId(UUID id, UUID organizationId);

    List<Member> findByOrganizationId(UUID organizationId);

    @Query("SELECT COALESCE(SUM(m.monthlyFee), 0) FROM Member m " +
            "WHERE m.organization.id = :organizationId " +
            "AND m.active = true")
    BigDecimal sumExpectedMonthlyFees(@Param("organizationId") UUID organizationId);


    @Query("SELECT new com.ump.finance.api.dashboard.dto.MonthlyPaymentPendingResponse(m.id, m.name, m.monthlyFee) " +
            "FROM Member m " +
            "WHERE m.organization.id = :organizationId " +
            "AND m.active = true " +
            "AND NOT EXISTS (" +
            "    SELECT 1 FROM MonthlyPayment mp " +
            "    WHERE mp.member = m " +
            "    AND mp.year = :year " +
            "    AND mp.month = :month" +
            ") ORDER BY m.name ASC")
    List<MonthlyPaymentPendingResponse> findPendingMembersByPeriod(
            @Param("organizationId") UUID organizationId,
            @Param("year") int year,
            @Param("month") int month
    );

    long countByOrganizationIdAndActiveTrue(UUID organizationId);

    @Query("SELECT COUNT(m) FROM Member m " +
            "WHERE m.organization.id = :organizationId " +
            "AND m.active = true " +
            "AND NOT EXISTS (" +
            "    SELECT 1 FROM MonthlyPayment mp " +
            "    WHERE mp.member = m AND mp.year = :year AND mp.month = :month)")
    long countPendingMembersByPeriod(
            @Param("organizationId") UUID organizationId,
            @Param("year") int year,
            @Param("month") int month);
}
