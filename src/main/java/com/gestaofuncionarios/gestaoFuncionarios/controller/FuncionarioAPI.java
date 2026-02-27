package com.gestaofuncionarios.gestaoFuncionarios.controller;

import com.gestaofuncionarios.gestaoFuncionarios.model.Funcionario;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/public/funcionario")
public interface FuncionarioAPI {

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    FuncionarioResponse postNovoFuncionario(@RequestBody @Valid FuncionarioRequest funcionarioRequest);

    @GetMapping(value = "/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    Funcionario buscaFuncionarioPorId(@PathVariable UUID id);

    @PutMapping(value = "/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    void atualizaFuncionarioPorId(@PathVariable UUID id,
                                  @RequestBody @Valid FuncionarioRequest funcionarioRequest);

    @DeleteMapping(value = "/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    void deletaFuncionarioPorId(@PathVariable UUID id);
}
