package com.example.demo.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Agent;
import com.example.demo.repository.AgentRepository;

@Service
public class AgentService {

    private final AgentRepository repository;

    public AgentService(AgentRepository repository) {
        this.repository = repository;
    }

    public List<Agent> getAllAgents() {
        return repository.findAll();
    }

    public Agent saveAgent(Agent agent) {
        return repository.save(agent);
    }
}
