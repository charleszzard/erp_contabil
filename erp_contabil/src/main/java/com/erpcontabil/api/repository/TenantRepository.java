package com.erpcontabil.api.repository;

import com.erpcontabil.api.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, UUID> {
    // Aqui você ganha métodos prontos: save(), findById(), findAll(), delete()
    
    // Método customizado mágico: O Spring cria o SQL sozinho baseado no nome
    boolean existsByCnpj(String cnpj);
}