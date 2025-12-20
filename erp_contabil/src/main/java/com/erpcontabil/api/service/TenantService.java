package com.erpcontabil.api.service;

import com.erpcontabil.api.entity.Tenant;
import com.erpcontabil.api.repository.TenantRepository;
import com.erpcontabil.api.exception.RegraNegocioException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TenantService {

    private final TenantRepository repository;

    // Injeção de dependência via construtor (boa prática)
    public TenantService(TenantRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Tenant criarEscritorio(Tenant tenant) {
        if (repository.existsByCnpj(tenant.getCnpj())) {
            throw new RegraNegocioException(
                "Já existe um escritório cadastrado com este CNPJ."
            );
        }
        return repository.save(tenant);
    }
}
