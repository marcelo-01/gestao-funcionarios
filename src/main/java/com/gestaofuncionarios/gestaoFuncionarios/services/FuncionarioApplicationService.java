package com.gestaofuncionarios.gestaoFuncionarios.services;

import com.gestaofuncionarios.gestaoFuncionarios.controller.FuncionarioRequest;
import com.gestaofuncionarios.gestaoFuncionarios.controller.FuncionarioResponse;
import com.gestaofuncionarios.gestaoFuncionarios.exceptions.FuncionarioJaExisteException;
import com.gestaofuncionarios.gestaoFuncionarios.exceptions.FuncionarioNaoEncontradoException;
import com.gestaofuncionarios.gestaoFuncionarios.model.Funcionario;
import com.gestaofuncionarios.gestaoFuncionarios.repository.FuncionarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FuncionarioApplicationService implements FuncionarioService{
    private final FuncionarioRepository funcionarioRepository;

    @Override
    public FuncionarioResponse criaNovoFuncionario(FuncionarioRequest funcionarioRequest){

        boolean funcionarioJaExiste = funcionarioRepository.existsByNomeAndDesignacaoAndSalarioAndNumeroTelefoneAndEndereco(
                funcionarioRequest.getNome(),
                funcionarioRequest.getDesignacao(),
                funcionarioRequest.getSalario(),
                funcionarioRequest.getNumeroTelefone(),
                funcionarioRequest.getEndereco()
        );
        if (funcionarioJaExiste){
            throw new FuncionarioJaExisteException();
        }

        Funcionario funcionarioCriado = funcionarioRepository.save(new Funcionario(funcionarioRequest));

        return new FuncionarioResponse(
                funcionarioCriado.getId(),
                funcionarioCriado.getNome()
        );
    }

    @Override
    public Funcionario obtemDadosFuncionario(UUID id){
        Funcionario funcionario = funcionarioRepository.findById(id).
                orElseThrow(() -> new FuncionarioNaoEncontradoException());
        return funcionario;
    }

    @Override
    public void atualizaFuncionario(UUID id, FuncionarioRequest funcionarioRequest) {
        Funcionario funcionario = funcionarioRepository.findById(id).
                orElseThrow(() -> new FuncionarioNaoEncontradoException());

        funcionario.atualizaFuncionario(funcionarioRequest);
        funcionarioRepository.save(funcionario);
    }

    @Override
    public void deletaFuncionarioPorId(UUID id) {
        funcionarioRepository.findById(id).
                orElseThrow(() -> new FuncionarioNaoEncontradoException());

        funcionarioRepository.deleteById(id);
    }
}
