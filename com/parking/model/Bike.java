package com.parking.model;

/**
 * Bike class extending Vehicle
 * Demonstrates Inheritance in OOP
 */
public class Bike extends Vehicle {
    private static final double HOURLY_RATE = 20.0; // INR or currency units per hour

    public Bike(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public String getVehicleType() {
        return "BIKE";
    }

    @Override
    public double getHourlyRate() {
        return HOURLY_RATE;
    }
}
