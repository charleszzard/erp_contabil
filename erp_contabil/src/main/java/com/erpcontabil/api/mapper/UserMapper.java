package com.erpcontabil.api.mapper;

import com.erpcontabil.api.dto.UserCreateDTO;
import com.erpcontabil.api.dto.UserResponseDTO;
import com.erpcontabil.api.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    // Ignoramos a senha aqui pois vamos setar manualmente criptografada
    @Mapping(target = "senha", ignore = true) 
    @Mapping(target = "tenant", ignore = true) // Setaremos manualmente no service
    User toEntity(UserCreateDTO dto);

    UserResponseDTO toDTO(User entity);
}