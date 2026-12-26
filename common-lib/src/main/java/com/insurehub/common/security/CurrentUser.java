package com.insurehub.common.security;

import java.util.Set;
import java.util.UUID;

public record CurrentUser(UUID id, String email, Set<String> roles) {
    public CurrentUser {
        if (id == null) {
            throw new IllegalArgumentException("User id is required");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("User email is required");
        }
        roles = roles == null ? Set.of() : Set.copyOf(roles);
    }

    public boolean hasRole(String role) {
        return role != null && roles.contains(role.trim().toUpperCase());
    }
}
