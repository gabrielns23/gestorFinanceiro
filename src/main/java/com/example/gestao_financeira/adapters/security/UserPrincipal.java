package com.example.gestao_financeira.adapters.security;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.gestao_financeira.models.user.User;

public class UserPrincipal implements UserDetails{
    private Long id;
    private String name;
    private String email;
    private String password;
    private boolean enabled;
    private boolean accountNonExpired;
    private boolean accountNonLocked;
    private boolean credentialsNonExpired;
    private Collection<? extends GrantedAuthority> authorities;

    public UserPrincipal(Long id, String name, String email, String password, 
                        boolean enabled, boolean accountNonExpired, boolean accountNonLocked,
                        boolean credentialsNonExpired, Collection<? extends GrantedAuthority> authorities){
        this.id = id;
        this.name = name;
        this.email = name;
        this.password = password;
        this.enabled = enabled;
        this.accountNonExpired = accountNonExpired;
        this.accountNonLocked = accountNonLocked;
        this.credentialsNonExpired = credentialsNonExpired;
        this.authorities = authorities;
    }

    public static UserPrincipal create(User user){
        Set<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName().name()))
                .collect(Collectors.toSet());
        
        return new UserPrincipal(user.getId(),
            user.getName(),
            user.getEmail(),
            user.getPassword(),
            user.isEnabled(),
            user.isAccountNonExpired(),
            user.isAccountNonLocked(),
            user.isCredentialsNonExpired(),
            authorities);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(){
        return authorities;
    }

    @Override
    public String getPassword(){
        return password;
    }


    @Override
    public String getUsername(){
        return email;
    }


    @Override
    public boolean isAccountNonExpired(){
        return accountNonExpired;
    }

    
    @Override
    public boolean isAccountNonLocked(){
        return accountNonLocked;
    }

    @Override
    public boolean isCredentialsNonExpired(){
        return credentialsNonExpired;
    }


    @Override
    public boolean isEnabled(){
        return enabled;
    }

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

}
