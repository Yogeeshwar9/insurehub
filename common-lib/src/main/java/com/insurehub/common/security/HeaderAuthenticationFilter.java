package com.insurehub.common.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public class HeaderAuthenticationFilter extends OncePerRequestFilter {

    public static final String USER_ID_HEADER = "X-User-Id";
    public static final String USER_EMAIL_HEADER = "X-User-Email";
    public static final String USER_ROLES_HEADER = "X-User-Roles";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String userId = request.getHeader(USER_ID_HEADER);
        String email = request.getHeader(USER_EMAIL_HEADER);
        String rolesHeader = request.getHeader(USER_ROLES_HEADER);

        boolean noIdentityHeaders = userId == null && email == null && rolesHeader == null;
        if (noIdentityHeaders) {
            filterChain.doFilter(request, response);
            return;
        }

        if (isBlank(userId) || isBlank(email) || rolesHeader == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid identity headers");
            return;
        }

        final CurrentUser currentUser;
        try {
            UUID id = UUID.fromString(userId.trim());
            Set<String> roles = Arrays.stream(rolesHeader.split(","))
                    .map(String::trim)
                    .filter(role -> !role.isEmpty())
                    .map(String::toUpperCase)
                    .collect(Collectors.toUnmodifiableSet());
            if (roles.isEmpty()) {
                throw new IllegalArgumentException("At least one role is required");
            }
            currentUser = new CurrentUser(id, email.trim(), roles);
        } catch (IllegalArgumentException exception) {
            SecurityContextHolder.clearContext();
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid identity headers");
            return;
        }

        var authorities = currentUser.roles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                .toList();
        var authentication = new UsernamePasswordAuthenticationToken(
                currentUser, null, authorities);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request, response);
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
