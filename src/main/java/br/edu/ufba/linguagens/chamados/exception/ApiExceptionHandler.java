package br.edu.ufba.linguagens.chamados.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> tratarErro(ResponseStatusException exception) {
        String mensagem = exception.getReason() != null ? exception.getReason() : "Erro na requisição";
        return ResponseEntity.status(exception.getStatusCode()).body(Map.of("erro", mensagem));
    }
}
