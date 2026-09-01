package com.ump.finance.api.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record RegisterRequest(
        @Email
        @NotBlank
        @Length(max=255)
        String email,
        @NotBlank
        @Length(min = 8)
        @Length(max = 255)
        String password,
        @NotBlank
        @Length(max = 255)
        String name,
        String pictureUrl
) {
}
