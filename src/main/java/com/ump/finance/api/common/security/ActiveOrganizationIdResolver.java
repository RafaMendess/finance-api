package com.ump.finance.api.common.security;

import com.ump.finance.api.common.exceptions.BadRequestException;
import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

import java.util.UUID;

@Component
public class ActiveOrganizationIdResolver implements HandlerMethodArgumentResolver {
    private static final String ORGANIZATION_HEADER = "X-Organization-Id";

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(ActiveOrganizationId.class)
                && parameter.getParameterType().equals(UUID.class);
    }

    @Override
    public @Nullable Object resolveArgument(
            MethodParameter parameter,
            @Nullable ModelAndViewContainer mavContainer,
            NativeWebRequest webRequest,
            @Nullable WebDataBinderFactory binderFactory
    ) {
        String header = webRequest.getHeader(ORGANIZATION_HEADER);

        if (header == null || header.isBlank()) {
            throw new BadRequestException("X-Organization-Id header is required");
        }

        try {
            return UUID.fromString(header);
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("X-Organization-Id header must be a valid UUID");
        }
    }
}
