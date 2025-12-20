package com.erpcontabil.api.service;

import com.erpcontabil.api.dto.EmpresaCreateDTO;
import com.erpcontabil.api.entity.Empresa;
import com.erpcontabil.api.entity.Tenant;
import com.erpcontabil.api.exception.RegraNegocioException;
import com.erpcontabil.api.repository.EmpresaRepository;
import com.erpcontabil.api.repository.TenantRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class EmpresaService {
    private final EmpresaRepository repository;
    private final TenantRepository tenantRepository;

    public EmpresaService(EmpresaRepository repository, TenantRepository tenantRepository) {
        this.repository = repository;
        this.tenantRepository = tenantRepository;
    }

    @Transactional
    public Empresa criar(Empresa empresa, UUID tenantId) {
        Tenant tenant = tenantRepository.findById(tenantId)
            .orElseThrow(() -> new RegraNegocioException("Escritório não encontrado"));
            
        if (repository.existsByCnpj(empresa.getCnpj())) {
            throw new RegraNegocioException("Empresa já cadastrada com este CNPJ");
        }

        empresa.setTenant(tenant);
        return repository.save(empresa);
    }

    public Page<Empresa> listarPorTenant(UUID tenantId, Pageable pageable) {
        return repository.findAllByTenantId(tenantId, pageable);
    }
}