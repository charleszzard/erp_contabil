package com.erpcontabil.api.controller;

import com.erpcontabil.api.dto.TenantCreateDTO;
import com.erpcontabil.api.dto.TenantResponseDTO;
import com.erpcontabil.api.entity.Tenant;
import com.erpcontabil.api.mapper.TenantMapper;
import com.erpcontabil.api.service.TenantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private final TenantService service;
    private final TenantMapper mapper;

    // Injetamos o Service E o Mapper
    public TenantController(TenantService service, TenantMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    // @Valid ativa as anotações do DTO (@NotBlank, @Size)
    public ResponseEntity<TenantResponseDTO> criar(@RequestBody @Valid TenantCreateDTO dto) {
        
        // 1. Converte DTO para Entidade
        Tenant tenantParaSalvar = mapper.toEntity(dto);
        
        // 2. Chama o Service (Regra de Negócio)
        Tenant tenantSalvo = service.criarEscritorio(tenantParaSalvar);
        
        // 3. Converte Entidade Salva para DTO de Resposta
        TenantResponseDTO resposta = mapper.toDTO(tenantSalvo);

        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }
}