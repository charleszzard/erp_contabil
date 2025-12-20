package com.erpcontabil.api.service;

import com.erpcontabil.api.dto.PlanoContaDTOs;
import com.erpcontabil.api.entity.PlanoConta;
import com.erpcontabil.api.entity.Tenant;
import com.erpcontabil.api.exception.RegraNegocioException;
import com.erpcontabil.api.repository.PlanoContaRepository;
import com.erpcontabil.api.repository.TenantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class PlanoContaService {

    private final PlanoContaRepository repository;
    private final TenantRepository tenantRepository;

    public PlanoContaService(PlanoContaRepository repository, TenantRepository tenantRepository) {
        this.repository = repository;
        this.tenantRepository = tenantRepository;
    }

    @Transactional
    public PlanoConta criar(PlanoConta conta, UUID tenantId) {
        Tenant tenant = tenantRepository.findById(tenantId)
            .orElseThrow(() -> new RegraNegocioException("Escritório não encontrado"));

        if (repository.existsByCodigoAndTenantId(conta.getCodigo(), tenantId)) {
            throw new RegraNegocioException("Já existe uma conta com este código");
        }

        conta.setTenant(tenant);
        return repository.save(conta);
    }

    public List<PlanoConta> listar(UUID tenantId) {
        return repository.findAllByTenantIdOrderByCodigoAsc(tenantId);
    }
}