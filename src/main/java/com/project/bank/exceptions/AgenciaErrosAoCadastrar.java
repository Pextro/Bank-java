package com.project.bank.exceptions;

public class AgenciaErrosAoCadastrar extends RuntimeException {
  public AgenciaErrosAoCadastrar(String mensagem) {
    super(mensagem);
  }
}
