package com.erpcontabil.api.service;

import com.erpcontabil.api.dto.UserCreateDTO;
import com.erpcontabil.api.entity.Tenant;
import com.erpcontabil.api.entity.User;
import com.erpcontabil.api.exception.RegraNegocioException;
import com.erpcontabil.api.repository.TenantRepository;
import com.erpcontabil.api.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final TenantRepository tenantRepository;
    private final PasswordEncoder passwordEncoder;

    // Injeção de dependências
    public UserService(UserRepository userRepository, TenantRepository tenantRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.tenantRepository = tenantRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User criarUsuario(UserCreateDTO dto, User usuarioMapeado) {
        // 1. Verificar se Tenant existe
        Tenant tenant = tenantRepository.findById(dto.getTenantId())
                .orElseThrow(() -> new RegraNegocioException("Escritório não encontrado com este ID"));

        // 2. Verificar email duplicado
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RegraNegocioException("Email já cadastrado");
        }

        // 3. Vincular e Criptografar
        usuarioMapeado.setTenant(tenant);
        usuarioMapeado.setSenha(passwordEncoder.encode(dto.getSenha())); // Criptografia aqui!

        return userRepository.save(usuarioMapeado);
    }
}