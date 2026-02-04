package com.example.ride_booking_api.controller;

import com.example.ride_booking_api.entity.Ride;
import com.example.ride_booking_api.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rides")  // Base URL: http://localhost:8080/api/rides
@CrossOrigin(origins = "http://localhost:5173") // Allow React (Vite) to access this
public class RideController {

    @Autowired
    private RideService rideService;

    // GET Request: Get all rides
    @GetMapping
    public List<Ride> getAllRides() {
        return rideService.getAllRides();
    }

    // POST Request: Add a new ride (for testing)
    @PostMapping
    public Ride createRide(@RequestBody Ride ride) {
        return rideService.createRide(ride);
    }// Add inside RideController class
    @PutMapping("/{id}/book")
    public Ride bookRide(@PathVariable Long id) {
        return rideService.bookRide(id);
    }
}