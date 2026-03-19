package com.poglotech.poglotech_erp.shared.security;

import lombok.Builder;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
@Builder
public class UserPrincipal implements UserDetails {

    private final UUID publicId;
    private final UUID headquarterId;
    private final String username;
    private final String password;
    private final List<String> roles;
    private final List<String> permissions;
    private final boolean enabled;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        Stream<SimpleGrantedAuthority> roleAuthorities = roles.stream().map(SimpleGrantedAuthority::new);
        Stream<SimpleGrantedAuthority> permissionAuthorities = permissions.stream().map(SimpleGrantedAuthority::new);

        return Stream.concat(roleAuthorities, permissionAuthorities).collect(Collectors.toList());
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return enabled;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }
    @Override
    public boolean isEnabled() {
        return enabled;
    }
}
