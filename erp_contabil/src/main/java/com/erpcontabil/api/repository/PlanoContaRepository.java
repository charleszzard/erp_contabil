package com.erpcontabil.api.repository;

import com.erpcontabil.api.entity.PlanoConta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface PlanoContaRepository extends JpaRepository<PlanoConta, UUID> {
    // Busca todas as contas do escritório ordenadas pelo código (1, 1.1, 1.2...)
    List<PlanoConta> findAllByTenantIdOrderByCodigoAsc(UUID tenantId);
    
    boolean existsByCodigoAndTenantId(String codigo, UUID tenantId);
}