package com.erpcontabil.api.controller;

import com.erpcontabil.api.dto.UserCreateDTO;
import com.erpcontabil.api.dto.UserResponseDTO;
import com.erpcontabil.api.entity.User;
import com.erpcontabil.api.mapper.UserMapper;
import com.erpcontabil.api.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;
    private final UserMapper mapper;

    public UserController(UserService service, UserMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> criar(@RequestBody @Valid UserCreateDTO dto) {
        User userMapeado = mapper.toEntity(dto);
        User novoUser = service.criarUsuario(dto, userMapeado);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toDTO(novoUser));
    }
}