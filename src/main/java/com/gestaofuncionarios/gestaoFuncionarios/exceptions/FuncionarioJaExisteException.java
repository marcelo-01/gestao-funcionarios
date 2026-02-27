package com.gestaofuncionarios.gestaoFuncionarios.exceptions;

public class FuncionarioJaExisteException extends RuntimeException{

    public FuncionarioJaExisteException() {
        super("Já existe um funcionário cadastrado com esses dados!");
    }
}
