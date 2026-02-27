package com.gestaofuncionarios.gestaoFuncionarios.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FuncionarioResponse {
    private UUID id;
    private String nome;
}
