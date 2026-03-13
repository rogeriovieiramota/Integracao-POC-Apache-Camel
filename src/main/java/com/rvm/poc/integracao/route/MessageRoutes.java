package com.rvm.poc.integracao.route;

import com.rvm.poc.integracao.dto.PersonMessage;
import com.rvm.poc.integracao.service.MessageConsumerService;
import com.rvm.poc.integracao.service.ValidationService;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class MessageRoutes extends RouteBuilder {

    private final ValidationService validationService;
    private final MessageConsumerService consumerService;

    public MessageRoutes(ValidationService validationService, MessageConsumerService consumerService) {
        this.validationService = validationService;
        this.consumerService = consumerService;
    }

    @Override
    public void configure() {

        // [INCLUÍDO] Rota PRODUTORA: recebe um PersonMessage e envia para a fila (SEDA)
        from("direct:sendPerson")
                .routeId("producer-route")
                .validate(body().isInstanceOf(PersonMessage.class))
                .bean(validationService, "validate")
                .to("seda:personQueue");

        // [INCLUÍDO] Rota CONSUMIDORA: lê da fila, valida novamente e consome (armazena/loga)
        from("seda:personQueue?size=100&concurrentConsumers=2")
                .routeId("consumer-route")
                .log("Consumindo mensagem: ${body}")
                .bean(validationService, "validate")
                .bean(consumerService, "consume");
    }
}
