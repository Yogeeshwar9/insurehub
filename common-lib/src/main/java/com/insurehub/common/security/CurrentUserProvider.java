package com.insurehub.common.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

public class CurrentUserProvider {

    public Optional<CurrentUser> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return Optional.empty();
        }
        Object principal = authentication.getPrincipal();
        return principal instanceof CurrentUser currentUser
                ? Optional.of(currentUser)
                : Optional.empty();
    }

    public CurrentUser requireCurrentUser() {
        return getCurrentUser().orElseThrow(
                () -> new IllegalStateException("No authenticated CurrentUser is available"));
    }
}
