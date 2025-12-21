package com.erpcontabil.api.exception;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class ResourceExceptionHandler {

    // 1. Tratamento para Regras de Negócio (Ex: CNPJ duplicado) -> Retorna 409 (Conflict) ou 400
    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<StandardError> regraNegocio(RegraNegocioException e, HttpServletRequest request) {
        StandardError err = StandardError.builder()
                .timestamp(Instant.now())
                .status(HttpStatus.CONFLICT.value()) // 409 Conflict é bom para duplicidade
                .error("Violação de Regra de Negócio")
                .message(e.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(err);
    }

    // 2. Tratamento para Validação de DTO (@NotBlank, @Size) -> Retorna 400 (Bad Request)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<StandardError> validacao(MethodArgumentNotValidException e, HttpServletRequest request) {
        List<FieldMessage> erros = new ArrayList<>();
        
        // Pega todos os campos que falharam na validação
        for (FieldError x : e.getBindingResult().getFieldErrors()) {
            erros.add(new FieldMessage(x.getField(), x.getDefaultMessage()));
        }

        StandardError err = StandardError.builder()
                .timestamp(Instant.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Erro de Validação")
                .message("Verifique os campos obrigatórios")
                .path(request.getRequestURI())
                .validacoes(erros) // Adiciona a lista de campos errados
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
    }
    
    // 3. (Opcional) Tratamento genérico para erros inesperados
    @ExceptionHandler(Exception.class)
    public ResponseEntity<StandardError> erroGenerico(Exception e, HttpServletRequest request) {
        StandardError err = StandardError.builder()
                .timestamp(Instant.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error("Erro Interno")
                .message("Ocorreu um erro inesperado. Contate o suporte.")
                .path(request.getRequestURI())
                .build();
        // Em produção, é bom logar o 'e.printStackTrace()' aqui para você ver, mas não devolver pro usuário
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
    }

    // 4. Tratamento para quando não encontra registro no banco (ID inexistente)
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<StandardError> entityNotFound(EntityNotFoundException e, HttpServletRequest request) {
        StandardError err = StandardError.builder()
                .timestamp(Instant.now())
                .status(HttpStatus.NOT_FOUND.value()) // Retorna 404
                .error("Recurso não encontrado")
                .message("O registro solicitado não existe.") // Ou e.getMessage() se quiser msg técnica
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
    }
}