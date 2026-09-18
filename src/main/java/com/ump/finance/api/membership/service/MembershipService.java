package com.ump.finance.api.membership.service;

import com.ump.finance.api.common.exceptions.BadRequestException;
import com.ump.finance.api.common.exceptions.ConflictException;
import com.ump.finance.api.common.exceptions.NotFoundException;
import com.ump.finance.api.common.exceptions.UnauthorizedException;
import com.ump.finance.api.common.utils.StringNormalizer;
import com.ump.finance.api.membership.dto.InviteMemberRequest;
import com.ump.finance.api.membership.dto.MembershipResponse;
import com.ump.finance.api.membership.dto.UpdateMembershipRequest;
import com.ump.finance.api.membership.entity.Membership;
import com.ump.finance.api.membership.entity.Role;
import com.ump.finance.api.membership.mapper.MembershipMapper;
import com.ump.finance.api.membership.repository.MembershipRepository;
import com.ump.finance.api.organization.repository.OrganizationRepository;
import com.ump.finance.api.user.entity.User;
import com.ump.finance.api.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MembershipService {
    private final MembershipRepository membershipRepository;
    private final UserRepository userRepository;
    private final OrganizationRepository organizationRepository;
    private final MembershipMapper membershipMapper;

    @Transactional(readOnly = true)
    public List<MembershipResponse> listAllMembershipByOrganization(UUID organizationId) {
        return membershipRepository.findByOrganizationId(organizationId).stream()
                .map(membershipMapper::toResponse)
                .toList();
    }

    @Transactional
    public MembershipResponse inviteMembership(
            UUID organizationId,
            InviteMemberRequest dto) {
        validateAssignableRole(dto.role());

        String email = StringNormalizer.normalizeEmail(dto.email());
        var user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found. Create an account first."));
        ensureUserIsActive(user);

        if (membershipRepository.existsByUserIdAndOrganizationId(user.getId(), organizationId)) {
            throw new ConflictException("User already belongs to this organization");
        }

        var organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new NotFoundException("Organization not found"));

        var membership = membershipMapper.toEntity(dto);
        membership.setUser(user);
        membership.setOrganization(organization);

        var saved = membershipRepository.save(membership);

        return membershipMapper.toResponse(saved);
    }

    @Transactional
    public MembershipResponse updateMembership(
            UUID organizationId,
            UUID membershipId,
            UpdateMembershipRequest dto) {
        var membership = membershipRepository.findById(membershipId)
                .orElseThrow(() -> new NotFoundException("Membership not found"));

        validateMembershipOrganization(membership, organizationId);

        if (membership.getRole() == Role.OWNER) {
            throw new UnauthorizedException("The owner role cannot be changed");
        }

        validateAssignableRole(dto.role());

        membershipMapper.updateEntity(dto, membership);
        return membershipMapper.toResponse(membership);
    }

    @Transactional
    public void removeMembership(UUID organizationId, UUID membershipId, UUID currentUserId) {
        var membership = membershipRepository.findById(membershipId)
                .orElseThrow(() -> new NotFoundException("Membership not found"));

        validateMembershipOrganization(membership, organizationId);

        if (membership.getRole() == Role.OWNER) {
            throw new UnauthorizedException("The owner cannot be removed");
        }

        if (membership.getUser().getId().equals(currentUserId)) {
            throw new UnauthorizedException("You cannot remove yourself from the organization");
        }

        membershipRepository.delete(membership);
    }

    private void validateMembershipOrganization(Membership membership, UUID organizationId) {
        if (!membership.getOrganization().getId().equals(organizationId)) {
            throw new NotFoundException("Membership not found");
        }
    }

    private void validateAssignableRole(Role role) {
        if (role == Role.OWNER) {
            throw new BadRequestException("The owner role cannot be assigned");
        }
    }

    private void ensureUserIsActive(User user) {
        if (!user.isEnabled()) {
            throw new NotFoundException("User not found. Create an account first.");
        }
    }
}
