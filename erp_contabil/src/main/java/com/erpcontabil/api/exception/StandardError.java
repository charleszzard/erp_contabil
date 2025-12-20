package com.erpcontabil.api.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StandardError {
    private Instant timestamp;
    private Integer status;
    private String error;
    private String message;
    private String path;

    // Apenas aparece no JSON se não for nulo (usado para erros de validação de campos)
    @JsonInclude(JsonInclude.Include.NON_NULL) 
    private List<FieldMessage> validacoes;
}

// Classe interna ou separada para representar erro em campo específico
@Data
@AllArgsConstructor
class FieldMessage {
    private String campo;
    private String mensagem;
}