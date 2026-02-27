package com.gestaofuncionarios.gestaoFuncionarios.repository;

import com.gestaofuncionarios.gestaoFuncionarios.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.UUID;

public interface FuncionarioRepository extends JpaRepository<Funcionario, UUID> {

    boolean existsByNomeAndDesignacaoAndSalarioAndNumeroTelefoneAndEndereco(
            String nome,
            String designacao,
            BigDecimal salario,
            String numeroTelefone,
            String endereco
    );
}
