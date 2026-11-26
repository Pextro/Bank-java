package com.project.bank.model;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

public abstract class Conta {

    @Id
    private String cpf;

    @Column
    private String numeroConta;

    @Column
    private String nomeProprietario;

    @Column
    private String numeroAgencia;

    @Column
    private String saldo;

    /*public Conta (String cpf, String saldo){
        this.cpf = cpf;
        this.saldo = saldo;
    };*/
    public String getcpf(){
        return this.cpf = cpf;
    }
    public void setcpf(String cpf){
        this.cpf= cpf;
    }
    public String getNumeroConta(){
        return this.numeroConta = numeroConta;
    }
    public void setNumeroConta(String numeroConta){
        this.numeroConta = numeroConta;
    }
    public String getNomeProprietario(){
        return  this.nomeProprietario = nomeProprietario;
    }
    public void setNomeProprietario(String nomeProprietario){
        this.nomeProprietario = nomeProprietario;
    }
    public String getNumeroAgencia(){
        return  this.numeroAgencia = numeroAgencia;
    }
    public void setNumeroAgencia(String numeroAgencia) {
        this.numeroAgencia = numeroAgencia;
    }
    public String getSaldo(){
        return this.saldo = saldo;
    }
    public void setSaldo(String saldo) {
        this.saldo = saldo;
    }
}
