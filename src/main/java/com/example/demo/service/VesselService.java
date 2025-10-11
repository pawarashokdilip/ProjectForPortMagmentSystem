package com.example.demo.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Vessel;
import com.example.demo.repository.VesselRepository;

@Service
public class VesselService {

    private final VesselRepository repository;

    public VesselService(VesselRepository repository) {
        this.repository = repository;
    }

    public List<Vessel> getAllVessels() {
        return repository.findAll();
    }

    public Vessel saveVessel(Vessel vessel) {
        return repository.save(vessel);
    }

    public Vessel getVesselById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteVessel(Long id) {
        repository.deleteById(id);
    }
}
	