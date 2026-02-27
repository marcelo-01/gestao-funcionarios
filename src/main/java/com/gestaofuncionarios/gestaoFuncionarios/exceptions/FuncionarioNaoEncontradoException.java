package com.gestaofuncionarios.gestaoFuncionarios.exceptions;

public class FuncionarioNaoEncontradoException extends RuntimeException {

    public FuncionarioNaoEncontradoException() {
        super("Funcionário não encontrado!");
    }
}
