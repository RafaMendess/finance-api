package com.ump.finance.api.user.dto;

public record UserResponse(
        String id,
        String email,
        String name,
        String pictureUrl
) {
}
