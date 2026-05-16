package com.parking.model;

/**
 * Truck class extending Vehicle
 * Demonstrates Inheritance in OOP
 */
public class Truck extends Vehicle {
    private static final double HOURLY_RATE = 100.0; // INR or currency units per hour

    public Truck(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public String getVehicleType() {
        return "TRUCK";
    }

    @Override
    public double getHourlyRate() {
        return HOURLY_RATE;
    }
}
