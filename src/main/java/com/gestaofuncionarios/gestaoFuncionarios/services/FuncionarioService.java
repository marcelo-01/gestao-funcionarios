package com.gestaofuncionarios.gestaoFuncionarios.services;

import com.gestaofuncionarios.gestaoFuncionarios.controller.FuncionarioRequest;
import com.gestaofuncionarios.gestaoFuncionarios.controller.FuncionarioResponse;
import com.gestaofuncionarios.gestaoFuncionarios.model.Funcionario;

import java.util.UUID;

public interface FuncionarioService {
    FuncionarioResponse criaNovoFuncionario(FuncionarioRequest funcionarioRequest);
    Funcionario obtemDadosFuncionario(UUID id);
    void atualizaFuncionario(UUID id, FuncionarioRequest funcionarioRequest);
    void deletaFuncionarioPorId(UUID id);
}
