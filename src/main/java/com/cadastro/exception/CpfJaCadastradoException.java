package com.cadastro.exception;

public class CpfJaCadastradoException extends RuntimeException {
    public CpfJaCadastradoException(String Cpf) {

        super("CPF já cadastrado " + Cpf);
    }
}
