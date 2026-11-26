package com.project.bank.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Agencia {

    @Id
    private int codigoAgencia;

    @Column
    private String nomeAgencia;

    public Agencia(int codigoAgencia, String nomeAgencia){
        this.codigoAgencia = codigoAgencia;
        this.nomeAgencia = nomeAgencia;
    }

    public Agencia() {

    }

    public int getCodigoAgencia(){
        return this.codigoAgencia;
    }

    public void setCodigoAgencia(int codigoAgencia){
        this.codigoAgencia = codigoAgencia;
    }

    public String getNomeAgencia(){
        return this.nomeAgencia;
    }

    public void setNomeAgencia(String nomeAgencia) {
        this.nomeAgencia = nomeAgencia;
    }
}
