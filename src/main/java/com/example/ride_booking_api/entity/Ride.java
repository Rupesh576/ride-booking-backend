package com.example.ride_booking_api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity                  // Tells Hibernate to make a table out of this class
@Table(name = "rides")   // Names the table "rides" in Postgres
@Data                    // Lombok: Generates Getters, Setters, toString
@NoArgsConstructor       // Lombok: Generates empty constructor
@AllArgsConstructor      // Lombok: Generates constructor with all arguments
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment ID (1, 2, 3...)
    private Long id;

    private String driverName;
    private String vehicleType; // e.g., "Sedan", "SUV"
    private int price;
    private String status;
    private String age;
    // e.g., "AVAILABLE", "BOOKED"

}