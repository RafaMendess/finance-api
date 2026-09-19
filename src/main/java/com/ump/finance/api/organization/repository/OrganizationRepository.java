package com.ump.finance.api.organization.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ump.finance.api.organization.entity.Organization;

@Repository 
public interface OrganizationRepository extends JpaRepository<Organization, UUID> {
    Optional<Organization> findById(UUID id);
}
