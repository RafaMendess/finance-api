package com.ump.finance.api.member.service;

import com.ump.finance.api.common.exceptions.NotFoundException;
import com.ump.finance.api.common.exceptions.BadRequestException;
import com.ump.finance.api.common.utils.StringNormalizer;
import com.ump.finance.api.member.dto.MemberRequest;
import com.ump.finance.api.member.dto.MemberRequestFilter;
import com.ump.finance.api.member.dto.MemberResponse;
import com.ump.finance.api.member.dto.UpdateMemberRequest;
import com.ump.finance.api.member.entity.Member;
import com.ump.finance.api.member.mapper.MemberMapper;
import com.ump.finance.api.member.repository.MemberRepository;
import com.ump.finance.api.organization.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    private final OrganizationRepository organizationRepository;
    private final MemberMapper memberMapper;

    @Transactional(readOnly = true)
    public List<MemberResponse> listAllMembers(UUID organizationId, MemberRequestFilter filter) {
        ensureOrganizationExists(organizationId);

        boolean activeOnly = filter == null || filter.activeOnly() == null || filter.activeOnly();
        List<Member> members = activeOnly
                ? memberRepository.findByActiveTrueAndOrganizationId(organizationId)
                : memberRepository.findByOrganizationId(organizationId);

        return members.stream().map(memberMapper::toResponse).toList();
    }

    @Transactional
    public MemberResponse createMember(UUID organizationId, MemberRequest dto) {
        var organization = organizationRepository.findById(organizationId)
                .orElseThrow(() -> new NotFoundException("Organization not found"));

        Member member = memberMapper.toEntity(dto);
        member.setName(StringNormalizer.trim(dto.name()));
        member.setPhone(StringNormalizer.trimToNull(dto.phone()));
        member.setOrganization(organization);

        return memberMapper.toResponse(memberRepository.save(member));
    }

    @Transactional
    public MemberResponse updateMember(UUID id, UUID organizationId, UpdateMemberRequest dto) {
        ensureOrganizationExists(organizationId);

        var member = findMemberInOrganization(id, organizationId);

        if (dto.name() != null && dto.name().isBlank()) {
            throw new BadRequestException("Member name cannot be blank");
        }

        memberMapper.update(dto, member);
        if (dto.name() != null) {
            member.setName(StringNormalizer.trim(dto.name()));
        }
        if (dto.phone() != null) {
            member.setPhone(StringNormalizer.trimToNull(dto.phone()));
        }
        return memberMapper.toResponse(member);
    }

    @Transactional(readOnly = true)
    public MemberResponse getMemberById(UUID id, UUID organizationId) {
        return memberMapper.toResponse(findMemberInOrganization(id, organizationId));
    }

    @Transactional
    public void deleteMember(UUID id, UUID organizationId) {
        var member = findMemberInOrganization(id, organizationId);
        member.setActive(false);
    }

    @Transactional
    public MemberResponse activateMember(UUID id, UUID organizationId) {
        var member = findMemberInOrganization(id, organizationId);
        member.setActive(true);
        return memberMapper.toResponse(member);
    }

    private void ensureOrganizationExists(UUID organizationId) {
        if (!organizationRepository.existsById(organizationId)) {
            throw new NotFoundException("Organization not found");
        }
    }

    private Member findMemberInOrganization(UUID id, UUID organizationId) {
        return memberRepository.findByIdAndOrganizationId(id, organizationId)
                .orElseThrow(() -> new NotFoundException("Member not found"));
    }
}
