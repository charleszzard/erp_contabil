package com.erpcontabil.api.repository;

import com.erpcontabil.api.entity.Lancamento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface LancamentoRepository extends JpaRepository<Lancamento, UUID> {
    // Busca lançamentos de uma empresa ordenados por data (mais recentes primeiro)
    Page<Lancamento> findAllByEmpresaIdOrderByDataLancamentoDesc(UUID empresaId, Pageable pageable);
}