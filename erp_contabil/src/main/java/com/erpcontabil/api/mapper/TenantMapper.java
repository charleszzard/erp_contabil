package com.erpcontabil.api.mapper;

import com.erpcontabil.api.dto.TenantCreateDTO;
import com.erpcontabil.api.dto.TenantResponseDTO;
import com.erpcontabil.api.entity.Tenant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

// 'componentModel = spring' permite injetar essa classe com @Autowired
@Mapper(componentModel = "spring") 
public interface TenantMapper {

    // Converte Input -> Entidade
    // Ignora ID e criadoEm pois são gerados automaticamente pelo Banco/JPA
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "criadoEm", ignore = true)
    Tenant toEntity(TenantCreateDTO dto);

    // Converte Entidade -> Response
    TenantResponseDTO toDTO(Tenant entity);
}