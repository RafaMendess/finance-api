package com.ump.finance.api.auth.dto;

import com.ump.finance.api.user.dto.UserResponse;

public record AuthResponse(
        UserResponse user,
        String accessToken,
        String refreshToken,
        long expiresInSeconds
) {
}
