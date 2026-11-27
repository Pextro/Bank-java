package com.project.bank.controller;

import com.project.bank.model.Funcionario;
import com.project.bank.service.FuncionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioService funcionarioService;

    @PostMapping("/create")
    public String criar(@RequestBody Funcionario funcionario) {
        funcionarioService.create(funcionario);
        return "Funcionário criado com sucesso!";
    }

    @GetMapping("/read")
    public Funcionario ler(@PathVariable String cpf) {
        return funcionarioService.read(cpf);
    }

    @GetMapping("/readAll")
    public Set<Funcionario> listarTodos() {
        return funcionarioService.readAll();
    }

    @PutMapping("/update")
    public Funcionario atualizar(@PathVariable String cpf, @RequestBody Funcionario novoFuncionario) {
        return funcionarioService.update(cpf, novoFuncionario);
    }

    @DeleteMapping("/delete")
    public String deletar(@PathVariable String cpf) {
        funcionarioService.delete(cpf);
        return "Funcionário deletado com sucesso!";
    }
}