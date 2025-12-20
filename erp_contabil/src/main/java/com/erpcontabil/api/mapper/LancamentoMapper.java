package com.erpcontabil.api.mapper;

import com.erpcontabil.api.dto.LancamentoDTOs;
import com.erpcontabil.api.entity.Lancamento;
import com.erpcontabil.api.entity.LancamentoItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LancamentoMapper {
    // Mapeamento manual para Response simplificado
    @Mapping(target = "data", source = "dataLancamento")
    LancamentoDTOs.Response toDTO(Lancamento entity);

    @Mapping(target = "contaNome", source = "conta.nome")
    @Mapping(target = "tipo", source = "tipoPartida")
    LancamentoDTOs.ItemResponse itemToDTO(LancamentoItem item);
}