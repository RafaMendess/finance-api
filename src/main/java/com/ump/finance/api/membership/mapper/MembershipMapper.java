package com.ump.finance.api.membership.mapper;

import com.ump.finance.api.membership.dto.InviteMemberRequest;
import com.ump.finance.api.membership.dto.MembershipResponse;
import com.ump.finance.api.membership.dto.UpdateMembershipRequest;
import com.ump.finance.api.membership.entity.Membership;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface MembershipMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "username", source = "user.name")
    @Mapping(target = "userEmail", source = "user.email")
    MembershipResponse toResponse(Membership membership);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "organization", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Membership toEntity(InviteMemberRequest request);

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "role", source = "role")
    void updateEntity(UpdateMembershipRequest request, @MappingTarget Membership membership);
}
