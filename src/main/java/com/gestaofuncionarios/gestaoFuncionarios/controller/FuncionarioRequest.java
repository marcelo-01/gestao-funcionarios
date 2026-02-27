package com.gestaofuncionarios.gestaoFuncionarios.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class FuncionarioRequest {

    @NotBlank(message = "Nome é obrigatório!")
    private String nome;
    @NotBlank(message = "Designação é obrigatória!")
    private String designacao;
    @NotNull(message = "Salálio é obrigatório!")
    @PositiveOrZero(message = "Salário não pode ser negativo!")
    private BigDecimal salario;
    @NotBlank(message = "Número de telefone é obrigatório!")
    private String numeroTelefone;
    @NotBlank(message = "Endereço é obrigatório!")
    private String endereco;

}
