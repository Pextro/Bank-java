package com.project.bank.service;

import com.project.bank.model.Cliente;

import java.util.Map;

public interface ClienteService {
    public   void create(Cliente cliente);

    public  Cliente read(String cpfCliente);

    public  void delete(String cpfCliente);

    public  Cliente update(String cpfCliente, Cliente novoCliente);

    public  Map<String, Cliente> readAll();
}