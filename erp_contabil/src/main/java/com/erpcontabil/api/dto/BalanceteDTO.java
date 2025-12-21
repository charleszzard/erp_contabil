package com.erpcontabil.api.dto;

import java.math.BigDecimal;

public record BalanceteDTO(
    String codigoConta,
    String nomeConta,
    String tipoConta, // ATIVO, PASSIVO, RECEITA, DESPESA
    BigDecimal totalDebitos,
    BigDecimal totalCreditos,
    BigDecimal saldo
) {
    // Construtor compacto para facilitar a criação no Service
    public BalanceteDTO(String codigoConta, String nomeConta, String tipoConta, BigDecimal totalDebitos, BigDecimal totalCreditos) {
        this(codigoConta, nomeConta, tipoConta, totalDebitos, totalCreditos, BigDecimal.ZERO);
    }
    
    // Método helper para criar uma cópia com o saldo atualizado
    public BalanceteDTO comSaldo(BigDecimal novoSaldo) {
        return new BalanceteDTO(codigoConta, nomeConta, tipoConta, totalDebitos, totalCreditos, novoSaldo);
    }
}