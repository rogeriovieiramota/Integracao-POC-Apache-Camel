package com.rvm.poc.integracao.controller;

import com.rvm.poc.integracao.dto.PersonMessage;
import jakarta.validation.Valid;
import org.apache.camel.ProducerTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final ProducerTemplate producerTemplate;

    public MessageController(ProducerTemplate producerTemplate) {
        this.producerTemplate = producerTemplate;
    }

    @PostMapping
    public ResponseEntity<String> send(@RequestBody @Valid PersonMessage message) {
        // [INCLUÍDO] Envia para a rota Camel (produtor)
        producerTemplate.sendBody("direct:sendPerson", message);
        return new ResponseEntity<>("Mensagem enviada para processamento.", HttpStatus.ACCEPTED);
    }

  

    
}