package com.project.bank.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity

public class Funcionario extends Pessoa {

    @Column
    private Cargo cargo;

    @Column
    private double salario;

    public Funcionario(String nome, String cpf, double salario, Cargo cargo) {
        super(nome, cpf);
        this.salario = salario;
        this.cargo = cargo;
    }
    public Funcionario(String nome, String cpf, double salario){
        super(nome, cpf);
        this.salario = salario;
    }

    public double getSalario() {

        return salario;
    }

    public void setSalario(double salario) {

        this.salario = salario;
    }


    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println(" | Salário: R$ " + salario);
    }

    public Cargo getCargo(){
        return cargo;
    }
    public void setCargo(Cargo cargo){
        this.cargo = cargo;
    }
}
