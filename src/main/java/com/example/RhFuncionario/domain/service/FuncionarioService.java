package com.example.RhFuncionario.domain.service;

import com.example.RhFuncionario.domain.dto.FuncionarioDTO;
import com.example.RhFuncionario.domain.model.Funcionario;
import com.example.RhFuncionario.domain.service.mapper.FuncionarioMapper;
import com.example.RhFuncionario.repository.FuncionarioRepositorio;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;


@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepositorio repository;

    @Autowired
    private FuncionarioMapper funcionarioMapper;

    public FuncionarioDTO save(FuncionarioDTO funcionarioDTO){
        Funcionario funcionario = funcionarioMapper.toEntity(funcionarioDTO);
        Funcionario funcionarioSalvo = repository.save(funcionario);
        return funcionarioMapper.toDTO(funcionarioSalvo);
    }

    public Optional<Funcionario> findById(UUID id){
        Optional<Funcionario> buscarFuncionario = repository.findById(id);
        return repository.findById(id);
    }

    public void delete(UUID id){
         repository.deleteById(id);
    }

    public Funcionario update(Funcionario funcioarioUpdate){
         Funcionario update = repository.findById(funcioarioUpdate.getId()).orElse(null);
         update.setCargo(funcioarioUpdate.getCargo());
         update.setSalario(funcioarioUpdate.getSalario());
         return repository.save(update);

    }
}
