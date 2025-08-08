package com.example.RhFuncionario.domain.service.mapper;

import com.example.RhFuncionario.domain.dto.FuncionarioDTO;
import com.example.RhFuncionario.domain.model.Funcionario;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", unmappedSourcePolicy = org.mapstruct.ReportingPolicy.WARN)
public interface FuncionarioMapper {

    FuncionarioDTO toDTO(Funcionario funcionario);

    Funcionario toEntity(FuncionarioDTO funcionarioDTO);

    List<FuncionarioDTO> toDtoList(List<Funcionario> funcionarios);
}
