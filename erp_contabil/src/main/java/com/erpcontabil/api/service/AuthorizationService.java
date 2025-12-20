package com.erpcontabil.api.service;

import com.erpcontabil.api.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthorizationService implements UserDetailsService {

    private final UserRepository repository;

    public AuthorizationService(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Busca o usuário pelo email
        UserDetails user = repository.findByEmail(username);
        
        if (user == null) {
            throw new UsernameNotFoundException("Usuário não encontrado");
        }
        
        return user;
    }
}