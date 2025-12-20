package com.erpcontabil.api.controller;

import com.erpcontabil.api.dto.PlanoContaDTOs;
import com.erpcontabil.api.entity.PlanoConta;
import com.erpcontabil.api.mapper.PlanoContaMapper;
import com.erpcontabil.api.service.PlanoContaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/planocontas")
public class PlanoContaController {

    private final PlanoContaService service;
    private final PlanoContaMapper mapper;

    public PlanoContaController(PlanoContaService service, PlanoContaMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<PlanoContaDTOs.Response> criar(@RequestBody @Valid PlanoContaDTOs.Create dto) {
        PlanoConta conta = mapper.toEntity(dto);
        PlanoConta salva = service.criar(conta, dto.tenantId());
        return ResponseEntity.status(201).body(mapper.toDTO(salva));
    }

    @GetMapping("/{tenantId}")
    public ResponseEntity<List<PlanoContaDTOs.Response>> listar(@PathVariable UUID tenantId) {
        var lista = service.listar(tenantId).stream()
                .map(mapper::toDTO)
                .toList();
        return ResponseEntity.ok(lista);
    }
}