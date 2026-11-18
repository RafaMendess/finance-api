package com.ump.finance.api.member.mapper;

import com.ump.finance.api.member.dto.MemberRequest;
import com.ump.finance.api.member.dto.MemberResponse;
import com.ump.finance.api.member.dto.UpdateMemberRequest;
import com.ump.finance.api.member.entity.Member;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MemberMapper {
    MemberResponse toResponse(Member member);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "organization", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "active", ignore = true)
    Member toEntity(MemberRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "organization", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "active", ignore = true)
    void update(UpdateMemberRequest request, @MappingTarget Member member);
}
