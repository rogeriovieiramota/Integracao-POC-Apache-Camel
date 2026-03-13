package com.rvm.poc.integracao.service;

import com.rvm.poc.integracao.dto.PersonMessage;
import com.rvm.poc.integracao.repository.InMemoryMessageStore;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumerService {
    private static final Logger log = LoggerFactory.getLogger(MessageConsumerService.class);
    private final InMemoryMessageStore store;

    public MessageConsumerService(InMemoryMessageStore store) {
        this.store = store;
    }

    public void consume(PersonMessage msg) {
        // [INCLUÍDO] Ação de consumo: armazenar e logar
        store.add(msg);
        log.info("Mensagem armazenada: {}", msg);
    }
}
