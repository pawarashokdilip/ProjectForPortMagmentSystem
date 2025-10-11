package com.example.demo.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "ports")
public class Port {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String portName;
    private String location;
    private String country;

    public Port() {}

    public Port(String portName, String location, String country) {
        this.portName = portName;
        this.location = location;
        this.country = country;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPortName() { return portName; }
    public void setPortName(String portName) { this.portName = portName; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}

