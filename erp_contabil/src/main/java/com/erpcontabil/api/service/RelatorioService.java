package com.erpcontabil.api.service;

import com.erpcontabil.api.dto.BalanceteDTO;
import com.erpcontabil.api.repository.LancamentoItemRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RelatorioService {

    private final LancamentoItemRepository itemRepository;

    public RelatorioService(LancamentoItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<BalanceteDTO> gerarBalancete(UUID empresaId) {
        // 1. Busca os dados brutos (somas de D e C)
        List<BalanceteDTO> linhas = itemRepository.gerarBalancetePorEmpresa(empresaId);

        // 2. Calcula o saldo líquido baseado no tipo da conta
        return linhas.stream().map(dto -> {
            BigDecimal saldoCalculado;
            
            // Regra de Ouro da Contabilidade
            if (isNaturezaDevedora(dto.tipoConta())) {
                saldoCalculado = dto.totalDebitos().subtract(dto.totalCreditos());
            } else {
                saldoCalculado = dto.totalCreditos().subtract(dto.totalDebitos());
            }

            return dto.comSaldo(saldoCalculado);
        }).collect(Collectors.toList());
    }

    private boolean isNaturezaDevedora(String tipo) {
        // ATIVO e DESPESA (e CUSTO) aumentam com Débito
        return "ATIVO".equals(tipo) || "DESPESA".equals(tipo) || "CUSTO".equals(tipo);
    }
}