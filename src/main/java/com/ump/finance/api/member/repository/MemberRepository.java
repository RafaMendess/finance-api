package com.ump.finance.api.member.repository;

import com.ump.finance.api.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MemberRepository extends JpaRepository<Member, UUID> {

    List<Member> findByActiveTrueAndOrganizationId(UUID organizationId);

    Optional<Member> findByIdAndOrganizationId(UUID id, UUID organizationId);

    Optional<Member> findByIdAndActiveTrueAndOrganizationId(UUID id, UUID organizationId);

    List<Member> findByOrganizationId(UUID organizationId);
}
