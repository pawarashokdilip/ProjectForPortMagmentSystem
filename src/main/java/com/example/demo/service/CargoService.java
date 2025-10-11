package com.example.demo.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Cargo;
import com.example.demo.repository.CargoRepository;

@Service
public class CargoService {

    private final CargoRepository repository;

    public CargoService(CargoRepository repository) {
        this.repository = repository;
    }

    public List<Cargo> getAllCargo() {
        return repository.findAll();
    }

    public Cargo saveCargo(Cargo cargo) {
        return repository.save(cargo);
    }

    public Cargo getCargoById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteCargo(Long id) {
        repository.deleteById(id);
    }
}
