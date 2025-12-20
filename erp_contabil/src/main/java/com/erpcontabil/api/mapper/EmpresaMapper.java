package com.erpcontabil.api.mapper;

import com.erpcontabil.api.dto.EmpresaCreateDTO;
import com.erpcontabil.api.dto.EmpresaResponseDTO;
import com.erpcontabil.api.entity.Empresa;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmpresaMapper {
    @Mapping(target = "tenant", ignore = true)
    Empresa toEntity(EmpresaCreateDTO dto);

    EmpresaResponseDTO toDTO(Empresa entity);
}