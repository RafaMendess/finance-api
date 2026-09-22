package com.ump.finance.api.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados públicos do usuário")
public record UserResponse(
        String id,
        String email,
        String name,
        String pictureUrl
) {
}
