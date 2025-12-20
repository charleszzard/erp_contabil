package com.erpcontabil.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public class PlanoContaDTOs {

    public record Create(
        @NotNull UUID tenantId,
        @NotBlank String codigo,
        @NotBlank String nome,
        @NotBlank String tipo, // ATIVO, PASSIVO, RECEITA, DESPESA
        Boolean aceitaLancamento
    ) {}

    public record Response(
        UUID id,
        String codigo,
        String nome,
        String tipo
    ) {}
}