package com.rvm.poc.integracao.repository;

import com.rvm.poc.integracao.dto.PersonMessage;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

@Repository
public class InMemoryMessageStore {
    private final List<PersonMessage> messages = Collections.synchronizedList(new LinkedList<>());

    public void add(PersonMessage msg) {
        messages.add(msg);
    }

    public List<PersonMessage> listAll() {
        return List.copyOf(messages);
    }

    public void clear() {
        messages.clear();
    }
}