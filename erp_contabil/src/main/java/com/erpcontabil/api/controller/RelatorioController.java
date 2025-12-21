package com.erpcontabil.api.controller;

import com.erpcontabil.api.dto.BalanceteDTO;
import com.erpcontabil.api.service.RelatorioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/relatorios")
public class RelatorioController {

    private final RelatorioService relatorioService;

    public RelatorioController(RelatorioService relatorioService) {
        this.relatorioService = relatorioService;
    }

    @GetMapping("/balancete/{empresaId}")
    public ResponseEntity<List<BalanceteDTO>> getBalancete(@PathVariable UUID empresaId) {
        var relatorio = relatorioService.gerarBalancete(empresaId);
        return ResponseEntity.ok(relatorio);
    }
}