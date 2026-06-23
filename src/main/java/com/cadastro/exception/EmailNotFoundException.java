package com.cadastro.exception;

public class EmailNotFoundException extends RuntimeException {
    public EmailNotFoundException(String email) {

        super("Email não encontrado: " + email);
    }
}
