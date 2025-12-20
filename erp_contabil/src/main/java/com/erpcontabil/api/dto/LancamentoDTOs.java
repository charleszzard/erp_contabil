package com.erpcontabil.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class LancamentoDTOs {

    public record Create(
        @NotNull UUID tenantId,
        @NotNull UUID empresaId,
        @NotNull LocalDate dataLancamento,
        String historico,
        @NotEmpty(message = "O lançamento deve ter pelo menos 2 itens")
        @Valid // Valida cada item da lista
        List<ItemCreate> itens
    ) {}

    public record ItemCreate(
        @NotNull UUID contaId,
        @Pattern(regexp = "[DC]", message = "Tipo deve ser D ou C") 
        String tipo, // D ou C
        @NotNull @Positive 
        BigDecimal valor
    ) {}

    public record Response(
        UUID id,
        LocalDate data,
        String historico,
        BigDecimal valorTotal,
        List<ItemResponse> itens
    ) {}
    
    public record ItemResponse(
        String contaNome,
        String tipo,
        BigDecimal valor
    ) {}
}