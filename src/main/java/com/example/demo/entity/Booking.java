package com.example.demo.entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    private Agent agent;

    @ManyToOne(fetch = FetchType.EAGER)
    private Vessel vessel;

    @ManyToOne(fetch = FetchType.EAGER)
    private Port port;

    @ManyToOne(fetch = FetchType.EAGER)
    private Cargo cargo;


    private String bookingDate;
    private String status;

    public Booking() {}

    public Booking(Agent agent, Vessel vessel, Port port, Cargo cargo, String bookingDate, String status) {
        this.agent = agent;
        this.vessel = vessel;
        this.port = port;
        this.cargo = cargo;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Agent getAgent() { return agent; }
    public void setAgent(Agent agent) { this.agent = agent; }
    public Vessel getVessel() { return vessel; }
    public void setVessel(Vessel vessel) { this.vessel = vessel; }
    public Port getPort() { return port; }
    public void setPort(Port port) { this.port = port; }
    public Cargo getCargo() { return cargo; }
    public void setCargo(Cargo cargo) { this.cargo = cargo; }
    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
