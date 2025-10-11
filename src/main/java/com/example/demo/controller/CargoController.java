package com.example.demo.controller;


import com.example.demo.entity.Cargo;
import com.example.demo.service.CargoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cargo")
@CrossOrigin(origins = "*")
public class CargoController {

    private final CargoService service;

    public CargoController(CargoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Cargo> getAllCargo() {
        return service.getAllCargo();
    }

    @GetMapping("/{id}")
    public Cargo getCargoById(@PathVariable Long id) {
        return service.getCargoById(id);
    }

    @PostMapping
    public Cargo saveCargo(@RequestBody Cargo cargo) {
        return service.saveCargo(cargo);
    }

    @PutMapping("/{id}")
    public Cargo updateCargo(@PathVariable Long id, @RequestBody Cargo updatedCargo) {
        Cargo existing = service.getCargoById(id);
        if (existing != null) {
            updatedCargo.setId(id);
            return service.saveCargo(updatedCargo);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteCargo(@PathVariable Long id) {
        service.deleteCargo(id);
    }
}
