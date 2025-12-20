package com.erpcontabil.api.controller;

import com.erpcontabil.api.dto.EmpresaCreateDTO;
import com.erpcontabil.api.dto.EmpresaResponseDTO;
import com.erpcontabil.api.entity.Empresa;
import com.erpcontabil.api.mapper.EmpresaMapper;
import com.erpcontabil.api.service.EmpresaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/empresas")
public class EmpresaController {

    private final EmpresaService service;
    private final EmpresaMapper mapper;

    public EmpresaController(EmpresaService service, EmpresaMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<EmpresaResponseDTO> criar(@RequestBody @Valid EmpresaCreateDTO dto) {
        Empresa empresa = mapper.toEntity(dto);
        Empresa salva = service.criar(empresa, dto.tenantId());
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toDTO(salva));
    }

    // GET /api/empresas/tenant/{id}
    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<Page<EmpresaResponseDTO>> listar(@PathVariable UUID tenantId, Pageable pageable) {
        // Converte a página de Entidades para página de DTOs
        Page<EmpresaResponseDTO> page = service.listarPorTenant(tenantId, pageable)
                .map(mapper::toDTO);
        return ResponseEntity.ok(page);
    }
}