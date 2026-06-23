package com.cadastro.exception;

public class FuncionarioNotFoundException extends RuntimeException {
    public FuncionarioNotFoundException(Long id) {

        super("Usuario não encontrado com id " + id);
    }
}
