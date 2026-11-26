package com.project.bank.exceptions;

public class FuncionarioErrosAoCadastrar extends RuntimeException {

    public FuncionarioErrosAoCadastrar(){
      super("Os campos precisam ser preenchidos");
    }

    public FuncionarioErrosAoCadastrar(String message) {
        super(message);
    }
}
