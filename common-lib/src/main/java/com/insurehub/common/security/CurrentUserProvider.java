package com.insurehub.common.security;

import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

public class CurrentUserProvider {
    public Optional<CurrentUser> getCurrentUser(){
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof CurrentUser currentUser) {
            return Optional.of(currentUser);
        }
        return Optional.empty();
    }
}
