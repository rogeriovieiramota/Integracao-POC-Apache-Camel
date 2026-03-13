package com.rvm.poc.integracao.controller;

import com.rvm.poc.integracao.dto.PersonMessage;
import com.rvm.poc.integracao.repository.InMemoryMessageStore;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class QueryController {

    private final InMemoryMessageStore store;

    public QueryController(InMemoryMessageStore store) {
        this.store = store;
    }

    @GetMapping
    public List<PersonMessage> listAll() {
        return store.listAll();
    }

    @DeleteMapping
    public void clear() {
        store.clear();
    }
}