package com.project.bank.exceptions;

public class ClienteErroAoDeletar extends RuntimeException {
    public ClienteErroAoDeletar(String message) {
        super(message);
    }
}
