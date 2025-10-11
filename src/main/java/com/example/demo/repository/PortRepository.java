package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Port;

public interface PortRepository  extends  JpaRepository<Port, Long>{

	List<Port> findAll();

}
