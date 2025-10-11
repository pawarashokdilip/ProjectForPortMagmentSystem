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

import com.example.demo.entity.Vessel;
import com.example.demo.service.VesselService;

@RestController
@RequestMapping("/api/vessels")
@CrossOrigin(origins = "*")
public class VesselController {

    private final VesselService service;

    public VesselController(VesselService service) {
        this.service = service;
    }

    @GetMapping
    public List<Vessel> getAllVessels() {
        return service.getAllVessels();
    }

    @GetMapping("/{id}")
    public Vessel getVesselById(@PathVariable Long id) {
        return service.getVesselById(id);
    }

    @PostMapping
    public Vessel saveVessel(@RequestBody Vessel vessel) {
        return service.saveVessel(vessel);
    }

    @PutMapping("/{id}")
    public Vessel updateVessel(@PathVariable Long id, @RequestBody Vessel updatedVessel) {
        Vessel existing = service.getVesselById(id);
        if (existing != null) {
            updatedVessel.setId(id);
            return service.saveVessel(updatedVessel);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteVessel(@PathVariable Long id) {
        service.deleteVessel(id);
    }
}
