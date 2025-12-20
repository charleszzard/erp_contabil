package com.erpcontabil.api.controller;

import com.erpcontabil.api.dto.LancamentoDTOs;
import com.erpcontabil.api.entity.Lancamento;
import com.erpcontabil.api.mapper.LancamentoMapper;
import com.erpcontabil.api.service.LancamentoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lancamentos")
public class LancamentoController {

    private final LancamentoService service;
    private final LancamentoMapper mapper;

    public LancamentoController(LancamentoService service, LancamentoMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<LancamentoDTOs.Response> criar(@RequestBody @Valid LancamentoDTOs.Create dto) {
        Lancamento salvo = service.criar(dto);
        return ResponseEntity.status(201).body(mapper.toDTO(salvo));
    }
}