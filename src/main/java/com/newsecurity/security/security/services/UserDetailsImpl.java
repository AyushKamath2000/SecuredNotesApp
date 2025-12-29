package com.newsecurity.security.security.services;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.newsecurity.security.models.User;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;


import java.util.Collection;
import java.util.List;
import java.util.Objects;

@NoArgsConstructor
@Data
public class UserDetailsImpl implements UserDetails {

    private static final Long serialVersionUID = 1L;

    private Long id;
    private String userName;
    private String email;

    @JsonIgnore
    private String password;

    private Boolean is2MfaEnabled;

    private Collection<? extends GrantedAuthority> authorities ;

    public UserDetailsImpl(Long id, String userName, String email, String password, Boolean is2MfaEnabled, List<GrantedAuthority> authorities) {
        this.id=id;
        this.userName=userName;
        this.email=email;
        this.password=password;
        this.is2MfaEnabled=is2MfaEnabled;
        this.authorities=authorities;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return userName;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public Boolean is2MfaEnabled() {
        return is2MfaEnabled;
    }

    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() != o.getClass())
            return false;
        UserDetailsImpl user = (UserDetailsImpl) o;
        return Objects.equals(id, user.id);
    }


    public static UserDetailsImpl build(User user) {
        GrantedAuthority authority = new SimpleGrantedAuthority(user.getRole().getRoleName().name());

        return new UserDetailsImpl(
                user.getUserId(),
                user.getUserName(),
                user.getEmail(),
                user.getPassword(),
                user.isTwoFactorEnabled(),
                List.of(authority)
        );
    }
}
