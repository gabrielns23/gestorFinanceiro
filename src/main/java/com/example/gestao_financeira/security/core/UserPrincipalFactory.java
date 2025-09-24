package com.example.gestao_financeira.security.core;



import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import com.example.gestao_financeira.adapters.security.UserPrincipal;
import com.example.gestao_financeira.models.user.User;

@Component
public class UserPrincipalFactory {
    
    public UserPrincipal fromUser(User user){
        return new UserPrincipal(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getPassword(),
            user.isEnabled(),
            user.isAccountNonExpired(),
            user.isAccountNonLocked(),
            user.isCredentialsNonExpired(),
            user.getRoles()
                .stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName().name()))
                .collect(Collectors.toSet())
        );
    }
}
