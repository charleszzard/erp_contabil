package com.erpcontabil.api.mapper;

import com.erpcontabil.api.dto.PlanoContaDTOs;
import com.erpcontabil.api.entity.PlanoConta;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PlanoContaMapper {
    @Mapping(target = "tenant", ignore = true)
    PlanoConta toEntity(PlanoContaDTOs.Create dto);

    PlanoContaDTOs.Response toDTO(PlanoConta entity);
}