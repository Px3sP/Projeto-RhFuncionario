package com.example.RhFuncionario.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Schema(description = "DTO para Funcionario")
public class FuncionarioDTO {


    @Schema(description = "Identificador único do funcionário")
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    public UUID id;

    @Schema(description = "Nome do funcionário")
    private String nome;

    @Schema(description = "CPF do funcionário")
    @Pattern(regexp = "\\d{11}", message = "CPF deve conter 11 dígitos")
    private String CPF;

    @Schema(description = "Email do funcionário")
    @Email(message = "Email inválido")
    private String email;

    @Schema(description = "Cargo do funcionário")
    private String cargo;

    @Schema(description = "Telefone do funcionário")
    private String telefone;

    @Schema(description = "Salário do funcionário")
    private double salario;

    @Schema(description = "Data de admissão do funcionário")
    private LocalDate dataAdmissao;


}
