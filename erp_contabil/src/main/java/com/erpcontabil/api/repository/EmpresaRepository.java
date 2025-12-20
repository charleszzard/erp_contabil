package com.erpcontabil.api.repository;

import com.erpcontabil.api.entity.Empresa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface EmpresaRepository extends JpaRepository<Empresa, UUID> {
    boolean existsByCnpj(String cnpj);
    
    // Busca paginada filtrando por escritório (Tenant)
    Page<Empresa> findAllByTenantId(UUID tenantId, Pageable pageable);
}