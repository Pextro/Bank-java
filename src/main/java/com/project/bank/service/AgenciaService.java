package com.project.bank.service;

import com.project.bank.model.Agencia;
import java.util.List;

public interface AgenciaService {
    void create(Agencia agencia);
    Agencia read(int codigoAgencia);
    void delete(int codigoAgencia);
    Agencia update(int codigoAgencia, Agencia novaAgencia);
    List<Agencia> readAll();
}