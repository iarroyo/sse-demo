package com.demo.sse.security;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;

import java.util.Map;

/**
 * Security principal for a logged-in user. Carries the user's ID and display name
 * alongside the username, so controllers can read them from the Authentication
 * without looking the user up again.
 */
@Getter
@EqualsAndHashCode(callSuper = true)
public class AuthenticatedUser extends User {

    private final String id;
    private final String displayName;

    public AuthenticatedUser(com.demo.sse.model.User user) {
        super(user.getUsername(), "{noop}" + user.getPassword(), AuthorityUtils.createAuthorityList("ROLE_USER"));
        this.id = user.getId();
        this.displayName = user.getDisplayName();
    }

    /** Public view of the user returned by the login and /me endpoints. */
    public Map<String, String> toResponse() {
        return Map.of(
                "id", id,
                "username", getUsername(),
                "displayName", displayName
        );
    }
}
