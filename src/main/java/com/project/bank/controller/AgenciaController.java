package com.project.bank.controller;

import com.project.bank.model.Agencia;
import com.project.bank.service.AgenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agencias")
public class AgenciaController {

    @Autowired
    private AgenciaService agenciaService;

    @PostMapping("/create")
    public ResponseEntity<Agencia> create(@RequestBody Agencia agencia) {
        agenciaService.create(agencia);
        return ResponseEntity.status(HttpStatus.CREATED).body(agencia);
    }

    @GetMapping("/read/{codigo}")
    public Agencia ler(@PathVariable int codigo) {
        return agenciaService.read(codigo);
    }

    @GetMapping
    public List<Agencia> listarTodas() {
        return agenciaService.readAll();
    }

    @PutMapping("/{codigo}")
    public Agencia atualizar(@PathVariable int codigo, @RequestBody Agencia novaAgencia) {
        return agenciaService.update(codigo, novaAgencia);
    }

    @DeleteMapping("/{codigo}")
    public String deletar(@PathVariable int codigo) {
        agenciaService.delete(codigo);
        return "Agência removida com sucesso!";
    }
}