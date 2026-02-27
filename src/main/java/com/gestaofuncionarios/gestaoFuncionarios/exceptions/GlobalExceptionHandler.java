package com.gestaofuncionarios.gestaoFuncionarios.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FuncionarioJaExisteException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiError handleFuncionarioJaExiste(FuncionarioJaExisteException e){
        return new ApiError(409, e.getMessage(), LocalDateTime.now());
    }

    @ExceptionHandler(FuncionarioNaoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiError handleFuncionarioNaoEncontrado(FuncionarioNaoEncontradoException e){
        return new ApiError(404, e.getMessage(), LocalDateTime.now());
    }
}
