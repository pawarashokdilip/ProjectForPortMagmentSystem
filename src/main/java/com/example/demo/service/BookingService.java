package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Booking;
import com.example.demo.repository.AgentRepository;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.CargoRepository;
import com.example.demo.repository.PortRepository;
import com.example.demo.repository.VesselRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private AgentRepository agentRepository;

    @Autowired
    private VesselRepository vesselRepository;

    @Autowired
    private PortRepository portRepository;

    @Autowired
    private CargoRepository cargoRepository;

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    public Booking saveBooking(Booking booking) {
        // Fetch real entities by ID
        if (booking.getAgent() != null && booking.getAgent().getId() != null) {
            booking.setAgent(agentRepository.findById(booking.getAgent().getId()).orElse(null));
        }
        if (booking.getVessel() != null && booking.getVessel().getId() != null) {
            booking.setVessel(vesselRepository.findById(booking.getVessel().getId()).orElse(null));
        }
        if (booking.getPort() != null && booking.getPort().getId() != null) {
            booking.setPort(portRepository.findById(booking.getPort().getId()).orElse(null));
        }
        if (booking.getCargo() != null && booking.getCargo().getId() != null) {
            booking.setCargo(cargoRepository.findById(booking.getCargo().getId()).orElse(null));
        }

        return bookingRepository.save(booking);
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}
