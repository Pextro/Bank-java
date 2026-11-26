package com.project.bank.service.impl;

import com.project.bank.constants.ConstantsAgencia;
import com.project.bank.exceptions.*;
import com.project.bank.model.Agencia;
import com.project.bank.repository.AgenciaRepository;
import com.project.bank.service.AgenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgenciaServiceImpl implements AgenciaService {

    @Autowired
    private AgenciaRepository repository;

    @Override
    public void create(Agencia agencia) {
        if (agencia == null) {
            throw new AgenciaErrosAoCadastrar(ConstantsAgencia.dadosInvalidos);
        }
        if (repository.existsById(agencia.getCodigoAgencia())) {
            throw new AgenciaErrosAoCadastrar(ConstantsAgencia.agenciaJaExiste);
        }
        repository.save(agencia);
    }

    @Override
    public Agencia read(int codigoAgencia) {
        return repository.findById(codigoAgencia)
                .orElseThrow(() -> new AgenciaErroAoLer(ConstantsAgencia.agenciaNaoEncontrada));
    }

    @Override
    public void delete(int codigoAgencia) {
        if (!repository.existsById(codigoAgencia)) {
            throw new AgenciaErroAoDeletar(ConstantsAgencia.agenciaNaoEncontrada);
        }
        repository.deleteById(codigoAgencia);
    }

    @Override
    public Agencia update(int codigoAgencia, Agencia novaAgencia) {
        if (novaAgencia == null) {
            throw new AgenciaErroAoAtualizar(ConstantsAgencia.dadosInvalidos);
        }
        if (!repository.existsById(codigoAgencia)) {
            throw new AgenciaErroAoAtualizar(ConstantsAgencia.agenciaNaoEncontrada);
        }

        novaAgencia.setCodigoAgencia(codigoAgencia);
        return repository.save(novaAgencia);
    }

    @Override
    public List<Agencia> readAll() {
        return repository.findAll();
    }
}