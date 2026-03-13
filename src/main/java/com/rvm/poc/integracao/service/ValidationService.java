package com.rvm.poc.integracao.service;

import com.rvm.poc.integracao.dto.PersonMessage;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class ValidationService {

    private static final Pattern CPF_PATTERN = Pattern.compile("\\d{11}");
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public void validate(PersonMessage msg) {
        if (msg == null) {
            throw new IllegalArgumentException("Mensagem nula");
        }
        if (!CPF_PATTERN.matcher(msg.cpf()).matches()) {
            throw new IllegalArgumentException("CPF inválido (esperado 11 dígitos)");
        }
        if (msg.nome() == null || msg.nome().isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        if (msg.email() == null || !EMAIL_PATTERN.matcher(msg.email()).matches()) {
            throw new IllegalArgumentException("E-mail inválido");
        }
    }
}