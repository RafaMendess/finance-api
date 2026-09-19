package com.ump.finance.api.orgConfig.repository;

import com.ump.finance.api.orgConfig.entity.OrganizationConfig;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrganizationConfigRepository extends JpaRepository<OrganizationConfig, UUID> {
    @EntityGraph(attributePaths = {"organization"})
    List<OrganizationConfig> findByOrganizationIdOrderByYearAsc(UUID organizationId);
    Optional<OrganizationConfig> findByOrganizationIdAndYear(UUID organizationId, Integer year);
    boolean existsByOrganizationIdAndYear(UUID organizationId, Integer year);
}
