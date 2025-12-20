package com.erpcontabil.api.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class UserResponseDTO {
    private UUID id;
    private String nomeCompleto;
    private String email;
    private String tipoUsuario;
}