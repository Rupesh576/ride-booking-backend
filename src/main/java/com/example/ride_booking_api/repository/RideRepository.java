package com.example.ride_booking_api.repository;

import com.example.ride_booking_api.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RideRepository extends JpaRepository<Ride, Long> {
    // That's it! You now have full CRUD capabilities.
}