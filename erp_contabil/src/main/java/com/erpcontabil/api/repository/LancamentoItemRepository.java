package com.erpcontabil.api.repository;

import com.erpcontabil.api.dto.BalanceteDTO;
import com.erpcontabil.api.entity.LancamentoItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface LancamentoItemRepository extends JpaRepository<LancamentoItem, UUID> {

    // Essa Query é mágica: Ela soma Débitos e Créditos separadamente e agrupa por conta!
    @Query("""
        SELECT new com.erpcontabil.api.dto.BalanceteDTO(
            c.codigo, 
            c.nome, 
            CAST(c.tipo AS string), 
            SUM(CASE WHEN i.tipoPartida = 'D' THEN i.valor ELSE 0 END), 
            SUM(CASE WHEN i.tipoPartida = 'C' THEN i.valor ELSE 0 END)
        )
        FROM LancamentoItem i
        JOIN i.conta c
        JOIN i.lancamento l
        WHERE l.empresa.id = :empresaId
        GROUP BY c.codigo, c.nome, c.tipo
        ORDER BY c.codigo ASC
    """)
    List<BalanceteDTO> gerarBalancetePorEmpresa(@Param("empresaId") UUID empresaId);
}