package com.insurehub.common.security;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CurrentUserProviderTest {

    private final CurrentUserProvider provider = new CurrentUserProvider();

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void returnsCurrentUserFromSecurityContext() {
        CurrentUser user = new CurrentUser(UUID.randomUUID(), "ravi@example.com", Set.of("CUSTOMER"));
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(user, null, Set.of()));

        assertEquals(user, provider.getCurrentUser().orElseThrow());
        assertEquals(user, provider.requireCurrentUser());
    }

    @Test
    void returnsEmptyWhenNoUserIsAuthenticated() {
        assertTrue(provider.getCurrentUser().isEmpty());
        assertThrows(IllegalStateException.class, provider::requireCurrentUser);
    }
}
