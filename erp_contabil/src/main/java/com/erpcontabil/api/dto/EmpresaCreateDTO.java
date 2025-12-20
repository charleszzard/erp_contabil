package com.erpcontabil.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
// import org.hibernate.validator.constraints.br.CNPJ; // Pode comentar a importação também se quiser
import java.util.UUID;

public record EmpresaCreateDTO(
    @NotNull UUID tenantId,
    @NotBlank String razaoSocial,
    
    @NotBlank 
    // @CNPJ(message = "CNPJ inválido")  <-- COMENTADO AQUI!
    String cnpj,
    
    @NotBlank String regimeTributario,
    @NotBlank @Email String emailContato
) {}