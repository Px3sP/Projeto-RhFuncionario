package com.example.RhFuncionario.repository;

import com.example.RhFuncionario.domain.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FuncionarioRepositorio extends JpaRepository<Funcionario, UUID> {
    Optional<Funcionario> findById(UUID id);
}
