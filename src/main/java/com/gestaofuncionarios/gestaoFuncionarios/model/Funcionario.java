package com.gestaofuncionarios.gestaoFuncionarios.model;

import com.gestaofuncionarios.gestaoFuncionarios.controller.FuncionarioRequest;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "funcionarios")
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 50, nullable = false)
    private String nome;

    @Column(length = 50, nullable = false)
    private String designacao;

    @Column(precision = 10, scale = 2)
    private BigDecimal salario;

    @Column(name = "numero_telefone", length = 13, nullable = false)
    private String numeroTelefone;

    @Column(length = 100, nullable = false)
    private String endereco;

    public Funcionario(FuncionarioRequest funcionarioRequest) {
        this.nome = funcionarioRequest.getNome();
        this.designacao = funcionarioRequest.getDesignacao();
        this.salario = funcionarioRequest.getSalario();
        this.numeroTelefone = funcionarioRequest.getNumeroTelefone();
        this.endereco = funcionarioRequest.getEndereco();
    }

    public void atualizaFuncionario(FuncionarioRequest funcionarioRequest){
        this.nome = funcionarioRequest.getNome();
        this.designacao = funcionarioRequest.getDesignacao();
        this.salario = funcionarioRequest.getSalario();
        this.numeroTelefone = funcionarioRequest.getNumeroTelefone();
        this.endereco = funcionarioRequest.getEndereco();
    }

}
