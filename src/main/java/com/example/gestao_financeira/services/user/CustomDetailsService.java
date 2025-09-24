package com.example.gestao_financeira.services.user;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.gestao_financeira.models.user.User;
import com.example.gestao_financeira.repositories.user.UserRepository;
import com.example.gestao_financeira.security.core.UserPrincipalFactory;

@Service
public class CustomDetailsService implements UserDetailsService{
    
    private final UserRepository userRepository;

    private final UserPrincipalFactory userPrincipalFactory;

    public CustomDetailsService(UserRepository userRepository, 
                                UserPrincipalFactory userPrincipalFactory){
        this.userRepository = userRepository;
        this.userPrincipalFactory = userPrincipalFactory;
    }

    @Override
    public com.example.gestao_financeira.adapters.security.UserPrincipal loadUserByUsername(String email) throws UsernameNotFoundException{
        User user = userRepository.findByEmail(email).orElseThrow(
            () -> new UsernameNotFoundException("Usuário não encontrado" + email)
        );

        return userPrincipalFactory.fromUser(user);
    }

}
