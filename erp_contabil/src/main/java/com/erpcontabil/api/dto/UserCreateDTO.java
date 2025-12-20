package com.erpcontabil.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.UUID;

@Data
public class UserCreateDTO {
    
    @NotNull(message = "O ID do escritório (tenant) é obrigatório")
    private UUID tenantId;

    @NotBlank(message = "Nome é obrigatório")
    private String nomeCompleto;

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Formato de email inválido")
    private String email;

    @NotBlank(message = "Senha é obrigatória")
    private String senha;
    
    private String tipoUsuario = "ADMIN"; // Padrão
}