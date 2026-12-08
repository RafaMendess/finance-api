package com.ump.finance.api.organization.service;

import java.util.List;
import java.util.UUID;

import com.ump.finance.api.organization.dto.MyOrganizationResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ump.finance.api.common.exceptions.BadRequestException;
import com.ump.finance.api.common.exceptions.NotFoundException;
import com.ump.finance.api.common.exceptions.UnauthorizedException;
import com.ump.finance.api.common.utils.StringNormalizer;
import com.ump.finance.api.membership.entity.Membership;
import com.ump.finance.api.membership.entity.Role;
import com.ump.finance.api.membership.repository.MembershipRepository;
import com.ump.finance.api.organization.dto.OrganizationRequest;
import com.ump.finance.api.organization.dto.OrganizationResponse;
import com.ump.finance.api.organization.dto.UpdateOrganizationRequest;
import com.ump.finance.api.organization.entity.Organization;
import com.ump.finance.api.organization.mapper.OrganizationMapper;
import com.ump.finance.api.organization.repository.OrganizationRepository;
import com.ump.finance.api.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrganizationService {
    private final OrganizationRepository organizationRepository;
    private final UserRepository userRepository;
    private final MembershipRepository membershipRepository;
    private final OrganizationMapper organizationMapper;

    @Transactional
    public OrganizationResponse create(OrganizationRequest dto, UUID currentUserId) {
        var currentUser = userRepository.findById(currentUserId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        Organization organization = organizationMapper.toEntity(dto);
        organization.setName(StringNormalizer.trim(dto.name()));
        organization.setType(StringNormalizer.trim(dto.type()));

        var savedOrganization = organizationRepository.save(organization);

        Membership membership = new Membership();
        membership.setUser(currentUser);
        membership.setOrganization(savedOrganization);
        membership.setRole(Role.OWNER);
        membershipRepository.save(membership);

        return organizationMapper.toResponse(savedOrganization);
    }

    @Transactional(readOnly = true)
    public OrganizationResponse getById(UUID organizationId) {
        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new NotFoundException("Organization not found"));

        return organizationMapper.toResponse(organization);
    }

    @Transactional(readOnly = true)
    public List<MyOrganizationResponse> getAllByUserId(UUID userId) {
        return membershipRepository.findByUserIdWithOrganization(userId).stream()
                .map(m -> MyOrganizationResponse.of(
                        organizationMapper.toResponse(m.getOrganization()),
                        m.getRole()))
                .toList();
    }

    @Transactional
    public OrganizationResponse updateOrganization(
            UUID organizationId,
            UUID currentUserId,
            UpdateOrganizationRequest dto) {
        var organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new NotFoundException("Organization not found"));

        var membership = membershipRepository.findByUserIdAndOrganizationId(currentUserId, organizationId)
                .orElseThrow(() -> new NotFoundException("User is not a member of this organization"));

        if (membership.getRole() != Role.ADMIN && membership.getRole() != Role.OWNER) {
            throw new UnauthorizedException("User does not have permission to update this organization");
        }

        if (dto.name() != null) {
            if (dto.name().isBlank()) {
                throw new BadRequestException("Organization name cannot be blank");
            }
            organization.setName(StringNormalizer.trim(dto.name()));
        }
        if (dto.type() != null) {
            if (dto.type().isBlank()) {
                throw new BadRequestException("Organization type cannot be blank");
            }
            organization.setType(StringNormalizer.trim(dto.type()));
        }

        return organizationMapper.toResponse(organization);
    }
}
