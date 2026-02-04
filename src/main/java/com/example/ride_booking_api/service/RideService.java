package com.example.ride_booking_api.service;

import com.example.ride_booking_api.entity.Ride;
import com.example.ride_booking_api.repository.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    // Method to get all rides from the database
    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }

    // Method to save a new ride to the database
    public Ride createRide(Ride ride) {
        return rideRepository.save(ride);
    }
    // Add inside RideService class
    public Ride bookRide(Long rideId) {
        Ride ride = rideRepository.findById(rideId).orElseThrow(() -> new RuntimeException("Ride not found"));
        ride.setStatus("BOOKED");
        return rideRepository.save(ride);
    }
}