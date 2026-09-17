package com.ump.finance.api.membership.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ump.finance.api.membership.entity.Membership;

public interface MembershipRepository extends JpaRepository<Membership, UUID> {
    Optional<Membership> findByUserIdAndOrganizationId(UUID userId, UUID organizationId);
    @Query("SELECT m FROM Membership m JOIN FETCH m.organization WHERE m.user.id = :userId ORDER BY m.createdAt")
    List<Membership> findByUserIdWithOrganization(@Param("userId") UUID userId);
    List<Membership> findByUserId(UUID userId);

    boolean existsByUserIdAndOrganizationId(UUID userId, UUID organizationId);


    @EntityGraph(attributePaths = "user")
    List<Membership> findByOrganizationId(UUID organizationId);
}
