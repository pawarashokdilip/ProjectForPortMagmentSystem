package com.example.demo.service;



import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Port;
import com.example.demo.repository.PortRepository;

@Service
public class PortService {

    private final PortRepository repository;

    public PortService(PortRepository repository) {
        this.repository = repository;
    }

    public List<Port> getAllPorts() {
        return repository.findAll();
    }

    public Port savePort(Port port) {
        return repository.save(port);
    }

    public Port getPortById(Long id) {
        return repository.findById(id).orElse(null); // ✅ safer
    }

    public void deletePort(Long id) {
        if (repository.existsById(id)) { // ✅ safe delete
            repository.deleteById(id);
        }
    }
}
