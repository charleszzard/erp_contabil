package com.erpcontabil.api.dto;
import java.util.UUID;

public record EmpresaResponseDTO(
    UUID id,
    String razaoSocial,
    String cnpj,
    String regimeTributario,
    String emailContato
) {}