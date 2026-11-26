package com.project.bank.controller;

import com.project.bank.model.Cliente;
import com.project.bank.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public String criar(@RequestBody Cliente cliente) {
        clienteService.create(cliente);
        return "Cliente cadastrado com sucesso!";
    }

    @GetMapping("/{cpf}")
    public Cliente ler(@PathVariable String cpf) {
        return clienteService.read(cpf);
    }

    @GetMapping
    public Map<String, Cliente> listarTodos() {
        return clienteService.readAll();
    }

    @PutMapping("/{cpf}")
    public Cliente atualizar(@PathVariable String cpf, @RequestBody Cliente novoCliente) {
        return clienteService.update(cpf, novoCliente);
    }

    @DeleteMapping("/{cpf}")
    public String deletar(@PathVariable String cpf) {
        clienteService.delete(cpf);
        return "Cliente removido com sucesso!";
    }
}