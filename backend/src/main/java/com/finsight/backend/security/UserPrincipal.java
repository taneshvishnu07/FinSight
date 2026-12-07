package com.finsight.backend.security;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.finsight.backend.entity.User;

/**
 * Adapter that lets Spring Security use our User entity. It supplies the user's role, email and
 * password hash.
 */
public class UserPrincipal implements UserDetails {

    private final User user;

    public UserPrincipal(User user) {
        this.user = user;
    }

    /**
     * Returns the underlying User entity.
     */
    public User getUser() {
        return user;
    }

    /**
     * Returns the user's role as a Spring authority.
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return Collections.singletonList(
                new SimpleGrantedAuthority(
                        "ROLE_" + user.getRole().name()
                )
        );
    }

    /**
     * Returns the password hash.
     */
    @Override
    public String getPassword() {

        return user.getPassword();
    }

    /**
     * Returns the email, which is used as the username.
     */
    @Override
    public String getUsername() {

        return user.getEmail();
    }

    /**
     * Accounts never expire in FinSight.
     */
    @Override
    public boolean isAccountNonExpired() {

        return true;
    }

    /**
     * Accounts are never locked in FinSight.
     */
    @Override
    public boolean isAccountNonLocked() {

        return true;
    }

    /**
     * Passwords never expire in FinSight.
     */
    @Override
    public boolean isCredentialsNonExpired() {

        return true;
    }

    /**
     * All accounts are enabled.
     */
    @Override
    public boolean isEnabled() {

        return Boolean.TRUE.equals(
                user.getEnabled());
    }
}