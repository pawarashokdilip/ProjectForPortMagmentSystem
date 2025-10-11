package com.example.demo.controller;


import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Port;
import com.example.demo.service.PortService;

@RestController
@RequestMapping("/api/ports")
public class PortController {

    private final PortService service;

    public PortController(PortService service) {
        this.service = service;
    }

    @GetMapping
    public List<Port> getAllPorts() {
        return service.getAllPorts();
    }

    @GetMapping("/{id}")
    public Port getPortById(@PathVariable Long id) {
        return service.getPortById(id);
    }

    @PostMapping
    public Port savePort(@RequestBody Port port) {
        return service.savePort(port);
    }

    @PutMapping("/{id}")
    public Port updatePort(@PathVariable Long id, @RequestBody Port updatedPort) {
        Port existing = service.getPortById(id);
        if (existing != null) {
            updatedPort.setId(id);
            return service.savePort(updatedPort);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deletePort(@PathVariable Long id) {
        service.deletePort(id);
    }
}
