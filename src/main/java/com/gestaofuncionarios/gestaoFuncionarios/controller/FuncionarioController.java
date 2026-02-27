package com.gestaofuncionarios.gestaoFuncionarios.controller;

import com.gestaofuncionarios.gestaoFuncionarios.model.Funcionario;
import com.gestaofuncionarios.gestaoFuncionarios.services.FuncionarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class FuncionarioController implements FuncionarioAPI {
    private final FuncionarioService funcionarioService;

    @Override
    public FuncionarioResponse postNovoFuncionario(FuncionarioRequest funcionarioRequest){
        FuncionarioResponse funcionarioCriado = funcionarioService.criaNovoFuncionario(funcionarioRequest);
        return funcionarioCriado;
    }

    @Override
    public Funcionario buscaFuncionarioPorId(UUID id) {
        return funcionarioService.obtemDadosFuncionario(id);
    }

    @Override
    public void atualizaFuncionarioPorId(UUID id, FuncionarioRequest funcionarioRequest) {
        funcionarioService.atualizaFuncionario(id, funcionarioRequest);
    }

    @Override
    public void deletaFuncionarioPorId(UUID id) {
        funcionarioService.deletaFuncionarioPorId(id);
    }
}
