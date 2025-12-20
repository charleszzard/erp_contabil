package com.erpcontabil.api.service;

import com.erpcontabil.api.dto.LancamentoDTOs;
import com.erpcontabil.api.entity.*;
import com.erpcontabil.api.exception.RegraNegocioException;
import com.erpcontabil.api.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class LancamentoService {

    private final LancamentoRepository repository;
    private final TenantRepository tenantRepository;
    private final EmpresaRepository empresaRepository;
    private final PlanoContaRepository contaRepository;

    public LancamentoService(LancamentoRepository repository, TenantRepository tenantRepository, EmpresaRepository empresaRepository, PlanoContaRepository contaRepository) {
        this.repository = repository;
        this.tenantRepository = tenantRepository;
        this.empresaRepository = empresaRepository;
        this.contaRepository = contaRepository;
    }

    @Transactional
    public Lancamento criar(LancamentoDTOs.Create dto) {
        // 1. Validar Tenant e Empresa
        Tenant tenant = tenantRepository.findById(dto.tenantId())
                .orElseThrow(() -> new RegraNegocioException("Escritório não encontrado"));
        Empresa empresa = empresaRepository.findById(dto.empresaId())
                .orElseThrow(() -> new RegraNegocioException("Empresa não encontrada"));

        // 2. Montar o Lançamento
        Lancamento lancamento = new Lancamento();
        lancamento.setTenant(tenant);
        lancamento.setEmpresa(empresa);
        lancamento.setDataLancamento(dto.dataLancamento());
        lancamento.setHistorico(dto.historico());

        BigDecimal somaDebito = BigDecimal.ZERO;
        BigDecimal somaCredito = BigDecimal.ZERO;

        // 3. Processar Itens
        for (LancamentoDTOs.ItemCreate itemDto : dto.itens()) {
            PlanoConta conta = contaRepository.findById(itemDto.contaId())
                    .orElseThrow(() -> new RegraNegocioException("Conta contábil não encontrada: " + itemDto.contaId()));

            LancamentoItem item = new LancamentoItem();
            item.setLancamento(lancamento);
            item.setConta(conta);
            item.setTipoPartida(itemDto.tipo());
            item.setValor(itemDto.valor());

            // Adiciona na lista (JPA vai salvar sozinho pelo Cascade)
            lancamento.getItens().add(item);

            // Somatórias
            if ("D".equals(itemDto.tipo())) {
                somaDebito = somaDebito.add(itemDto.valor());
            } else {
                somaCredito = somaCredito.add(itemDto.valor());
            }
        }

        // 4. Regra das Partidas Dobradas
        if (somaDebito.compareTo(somaCredito) != 0) {
            throw new RegraNegocioException("Lançamento inválido! A soma dos Débitos (" + somaDebito + ") difere da soma dos Créditos (" + somaCredito + ")");
        }

        lancamento.setValorTotal(somaDebito); // O valor do lançamento é o total movimentado

        return repository.save(lancamento);
    }
}