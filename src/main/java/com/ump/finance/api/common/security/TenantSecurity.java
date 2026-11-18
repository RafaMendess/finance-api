package com.ump.finance.api.common.security;

import java.util.UUID;
import java.util.Locale;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.ump.finance.api.membership.entity.Role;
import com.ump.finance.api.membership.repository.MembershipRepository;
import com.ump.finance.api.user.entity.User;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Component("tenantSecurity")
@RequiredArgsConstructor 
public class TenantSecurity {
    private final MembershipRepository membershipRepository;
    private final HttpServletRequest request;

    public boolean hasRole(String requiredRole){
        String orgIdHeader = request.getHeader("X-Organization-Id");
        if (orgIdHeader == null || orgIdHeader.isBlank()) {
            return false;
        }

        try {
            return hasRole(UUID.fromString(orgIdHeader), requiredRole);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public boolean hasRole(UUID organizationId, String requiredRole) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || !(authentication.getPrincipal() instanceof User currentUser)) {
            return false;
        }

        UUID userId = currentUser.getId();

        return membershipRepository.findByUserIdAndOrganizationId(userId, organizationId)
        .map(m -> {
            Role role = m.getRole();

            return switch (requiredRole == null ? "" : requiredRole.toUpperCase(Locale.ROOT)) {
                case "OWNER" -> role == Role.OWNER;
                case "ADMIN" -> role == Role.ADMIN || role == Role.OWNER;
                case "MEMBER" -> true;
                default -> false;
            };
        }).orElse(false);
    }
}
