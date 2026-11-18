package com.ump.finance.api.user.mapper;

import com.ump.finance.api.user.dto.UserResponse;
import com.ump.finance.api.user.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toResponse(User user);
}
