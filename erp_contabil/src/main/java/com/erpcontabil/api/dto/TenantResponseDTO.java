package com.erpcontabil.api.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class TenantResponseDTO {
    private UUID id;
    private String nomeFantasia;
    private String cnpj;
    private LocalDateTime criadoEm;
    //Não retorna dados internos irrelevantes para o cliente
}