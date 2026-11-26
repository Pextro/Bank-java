package com.project.bank.service.impl;

import com.project.bank.constants.ConstantsCliente;
import com.project.bank.exceptions.*;
import com.project.bank.model.Cliente;
import com.project.bank.repository.ClienteRepository;
import com.project.bank.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository repository;

    @Override
    public void create(Cliente cliente) {
        if (cliente == null) {
            throw new ClienteErroAoCadastrar(ConstantsCliente.dadosInvalidos);
        }
        if (cliente.getCpf() == null || cliente.getCpf().trim().isEmpty()) {
            throw new ClienteErroAoCadastrar(ConstantsCliente.cpfInvalido);
        }
        if (repository.existsById(cliente.getCpf())) {
            throw new ClienteErroAoCadastrar(ConstantsCliente.clienteJaExiste);
        }
        if (cliente.getLimiteCredito() < 0) {
            throw new ClienteErroAoCadastrar(ConstantsCliente.limiteInvalido);
        }

        repository.save(cliente);
    }

    @Override
    public Cliente read(String cpfCliente) {
        if (cpfCliente == null || cpfCliente.trim().isEmpty()) {
            throw new ClienteErroAoLer(ConstantsCliente.cpfInvalido);
        }
        return repository.findById(cpfCliente)
                .orElseThrow(() -> new ClienteErroAoLer(ConstantsCliente.clienteNaoEncontrado));
    }

    @Override
    public void delete(String cpfCliente) {
        if (cpfCliente == null || cpfCliente.trim().isEmpty()) {
            throw new ClienteErroAoDeletar(ConstantsCliente.cpfInvalido);
        }
        if (!repository.existsById(cpfCliente)) {
            throw new ClienteErroAoDeletar(ConstantsCliente.clienteNaoEncontrado);
        }
        repository.deleteById(cpfCliente);
    }

    @Override
    public Cliente update(String cpfCliente, Cliente novoCliente) {
        if (cpfCliente == null || cpfCliente.trim().isEmpty()) {
            throw new ClienteErroAoAtualizar(ConstantsCliente.cpfInvalido);
        }
        if (novoCliente == null) {
            throw new ClienteErroAoAtualizar(ConstantsCliente.dadosInvalidos);
        }
        if (!repository.existsById(cpfCliente)) {
            throw new ClienteErroAoAtualizar(ConstantsCliente.clienteNaoEncontrado);
        }
        if (novoCliente.getLimiteCredito() < 0) {
            throw new ClienteErroAoAtualizar(ConstantsCliente.limiteInvalido);
        }

        novoCliente.setCpf(cpfCliente);
        return repository.save(novoCliente);
    }

    @Override
    public Map<String, Cliente> readAll() {
        List<Cliente> clientes = repository.findAll();
        return clientes.stream()
                .collect(Collectors.toMap(Cliente::getCpf, cliente -> cliente));
    }
}