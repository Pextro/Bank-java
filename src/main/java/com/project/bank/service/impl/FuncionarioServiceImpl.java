package com.project.bank.service.impl;

import com.project.bank.constants.ConstantsFuncionario;
import com.project.bank.exceptions.*;
import com.project.bank.model.Funcionario;
import com.project.bank.repository.FuncionarioRepository;
import com.project.bank.service.FuncionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class FuncionarioServiceImpl implements FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    @Override
    public void create(Funcionario funcionario) {
        if (funcionario == null) {
            throw new FuncionarioErrosAoCadastrar(ConstantsFuncionario.sintaxeErroNome);
        }
        if (repository.existsById(funcionario.getCpf())) {
            throw new FuncionarioErrosAoCadastrar(ConstantsFuncionario.funcionarioJaExiste);
        }
        if (funcionario.getSalario() < 1621) {
            throw new FuncionarioErrosAoCadastrar(ConstantsFuncionario.salarioMinimo);
        }
        repository.save(funcionario);
    }

    @Override
    public Funcionario read(String cpf) {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new FuncionarioErroAoLer(ConstantsFuncionario.sintaxeErroCpf);
        }
        return repository.findById(cpf)
                .orElseThrow(() -> new FuncionarioErroAoLer(ConstantsFuncionario.funcioanrioNaoEncontrado));
    }

    @Override
    public void delete(String cpf) {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new FuncionarioErroAoDeletar(ConstantsFuncionario.sintaxeErroCpf);
        }
        if (!repository.existsById(cpf)) {
            throw new FuncionarioErroAoDeletar(ConstantsFuncionario.funcioanrioNaoEncontrado);
        }
        repository.deleteById(cpf);
    }

    @Override
    public Funcionario update(String cpf, Funcionario novoFuncionario) {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new FuncionarioErroAoAtualizar(ConstantsFuncionario.sintaxeErroCpf);
        }
        if (novoFuncionario == null) {
            throw new FuncionarioErroAoAtualizar(ConstantsFuncionario.sintaxeErroNome);
        }

        Funcionario funcionarioAntigo = repository.findById(cpf)
                .orElseThrow(() -> new FuncionarioErroAoAtualizar(ConstantsFuncionario.funcioanrioNaoEncontrado));

        if (novoFuncionario.getSalario() < funcionarioAntigo.getSalario()) {
            throw new FuncionarioErroAoAtualizar(ConstantsFuncionario.reducaoSalarialNaoPermitida + funcionarioAntigo.getSalario());
        }
        if (novoFuncionario.getSalario() < 1621) {
            throw new FuncionarioErroAoAtualizar(ConstantsFuncionario.salarioMinimo);
        }

        novoFuncionario.setCpf(cpf);
        return repository.save(novoFuncionario);
    }

    @Override
    public Set<Funcionario> readAll() {
        return new HashSet<>(repository.findAll());
    }
}