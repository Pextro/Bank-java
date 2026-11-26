package com.project.bank.exceptions;

public class ClienteErroAoCadastrar extends RuntimeException {
    public ClienteErroAoCadastrar(String message) {
        super(message);
    }
}
