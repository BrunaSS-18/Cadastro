package com.cadastro.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> errosDeValidacao(MethodArgumentNotValidException erro) {
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("erro", "Dados inválidos");
        resposta.put("status", 400);
        resposta.put("timestamp", LocalDateTime.now().toString());

        List<Map<String, String>> detalhes = new ArrayList<>();

        erro.getBindingResult().getAllErrors().forEach((error) -> {
            String campoQueDeuErro = ((FieldError) error).getField();
            String mensagemDeErro = error.getDefaultMessage();

            Map<String, String> detalheItem = new HashMap<>();
            detalheItem.put("campo", campoQueDeuErro);
            detalheItem.put("mensagem", mensagemDeErro);
            detalhes.add(detalheItem);
        });

        resposta.put("detalhes", detalhes);

        return new ResponseEntity<>(resposta, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({
            CpfJaCadastradoException.class,
            EmailNotFoundException.class,
            ValidacaoException.class
    })
    public ResponseEntity<Map<String, Object>> handleErrosGenericos(RuntimeException erro) {
        Map<String, Object> resposta = new HashMap<>();

        resposta.put("erro", erro.getMessage());
        resposta.put("status", 400);
        resposta.put("timestamp", LocalDateTime.now().toString());

        return new ResponseEntity<>(resposta, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(FuncionarioNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(FuncionarioNotFoundException erro) {
        Map<String, Object> resposta = new HashMap<>();

        resposta.put("erro", erro.getMessage());
        resposta.put("status", 404);
        resposta.put("timestamp", LocalDateTime.now().toString());

        return new ResponseEntity<>(resposta, HttpStatus.NOT_FOUND);
    }
}