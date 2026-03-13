package com.rvm.poc.integracao.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record PersonMessage(
                             @NotBlank(message = "CPF é obrigatório")
                             @Pattern(regexp = "\\d{11}", message = "CPF deve conter 11 dígitos numéricos")
                             String cpf,

                             @NotBlank(message = "Nome é obrigatório")
                             String nome,

                             @NotBlank(message = "E-mail é obrigatório")
                             @Email(message = "E-mail inválido")
                             String email
) { }