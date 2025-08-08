package com.example.RhFuncionario.controller;

import com.example.RhFuncionario.domain.dto.FuncionarioDTO;
import com.example.RhFuncionario.domain.model.Funcionario;
import com.example.RhFuncionario.domain.service.FuncionarioService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(value = "/funcionario")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    @Operation(summary = "Salvar Funcionario", description = "Salva um novo funcionario no banco de dados.")
    @PostMapping(path = "/save")
    public ResponseEntity<FuncionarioDTO> save(@RequestBody FuncionarioDTO funcionario){
        return ResponseEntity.ok(service.save(funcionario));
    }

    @Operation(summary = "Atualizar Funcionario", description = "Atualiza os dados do funcionario existente no banco de dados.")
    @PutMapping(path = "/update/{id}")
    public ResponseEntity<Funcionario> update(@RequestBody Funcionario funcionario, @PathVariable("id") UUID id){
        return ResponseEntity.ok(service.update(funcionario));
    }
    @Operation(summary = "Deletar Funcionario", description = "Deleta um funcionario do banco de dados pelo ID informado.")
    @DeleteMapping(path = "/delete/{id}")
    public void delete(@PathVariable("id") UUID id){
        service.delete(id);
    }

    @Operation(summary = "Buscar Funcionario por ID", description = "Retorna um funcionario pelo ID informado.")
    @GetMapping(path = "/getId/{id}")
    public ResponseEntity<Optional<Funcionario>> findById(@RequestParam("id") UUID id){
        Optional<Funcionario> getFunc = service.findById(id);
        return ResponseEntity.ok(getFunc);
    }

}