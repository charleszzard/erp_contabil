package com.erpcontabil.api.repository;

import com.erpcontabil.api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    // Usaremos para o login: buscar usuário pelo email
    UserDetails findByEmail(String email);
    
    // Usaremos para validação no cadastro
    boolean existsByEmail(String email);
}