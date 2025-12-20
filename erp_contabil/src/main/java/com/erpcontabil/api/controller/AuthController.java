package com.erpcontabil.api.controller;

import com.erpcontabil.api.dto.LoginDTO;
import com.erpcontabil.api.dto.TokenResponseDTO;
import com.erpcontabil.api.entity.User;
import com.erpcontabil.api.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AuthController(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public TokenResponseDTO login(@RequestBody @Valid LoginDTO data) {
        // O Spring Security faz a mágica de bater a senha criptografada
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.email(), data.senha());
        var auth = authenticationManager.authenticate(usernamePassword);

        // Se passar, gera o token
        var token = tokenService.gerarToken((User) auth.getPrincipal());

        return new TokenResponseDTO(token);
    }
}