package com.restaurante.kitchen_api.shared.globalexception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<ErroResposta> handleRegraNegocio(RegraNegocioException exception) {
        ErroResposta erro = new ErroResposta(
            LocalDateTime.now(),
            exception.getStatus().value(),
            exception.getMessage()
        );
        return ResponseEntity.status(exception.getStatus()).body(erro);
    }

    //Ainda esta aqui por conta da transicao
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErroResposta> handleResponseStatus(ResponseStatusException exception) {
        ErroResposta erro = new ErroResposta(
            LocalDateTime.now(),
            exception.getStatusCode().value(),
            exception.getReason() != null ? exception.getReason() : "Erro inesperado"
        );
        return ResponseEntity.status(exception.getStatusCode()).body(erro);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResposta> handleGenericException(Exception ex) {
        
        ErroResposta erro = new ErroResposta(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Ocorreu um erro interno inesperado no servidor."
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }

}
