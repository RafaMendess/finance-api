    package com.ump.finance.api.common.security;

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
        @Override
        public boolean supportsParameter(MethodParameter parameter) {
            return parameter.hasParameterAnnotation(ActiveOrganizationId.class)
                    && parameter.getParameterType().equals(UUID.class);
        }

        @Override
        public @Nullable Object resolveArgument(MethodParameter parameter, @Nullable ModelAndViewContainer mavContainer,
                                                NativeWebRequest webRequest,
                                                @Nullable WebDataBinderFactory binderFactory)
                throws Exception {
            String header = webRequest.getHeader("X-Organization-Id");

            if(header == null || header.isBlank()){
                throw new IllegalArgumentException("Organization ID is required in header");
            }

            return UUID.fromString(header);
        }
    }
