package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Vessel;

public interface VesselRepository extends JpaRepository<Vessel,Long> {

}
