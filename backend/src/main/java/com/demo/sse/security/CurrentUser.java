package com.demo.sse.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

/**
 * Reads the signed-in user from the security context. Generated API delegates
 * don't receive the Authentication as a parameter, so they use this instead.
 */
public final class CurrentUser {

    private CurrentUser() {
    }

    public static Optional<AuthenticatedUser> find() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && auth.getPrincipal() instanceof AuthenticatedUser user) {
            return Optional.of(user);
        }
        return Optional.empty();
    }

    /** @throws UnauthenticatedException if no user is signed in, mapped to 401 */
    public static AuthenticatedUser require() {
        return find().orElseThrow(UnauthenticatedException::new);
    }
}
