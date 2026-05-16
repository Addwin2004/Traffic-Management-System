package com.parking.model;

/**
 * Car class extending Vehicle
 * Demonstrates Inheritance in OOP
 */
public class Car extends Vehicle {
    private static final double HOURLY_RATE = 50.0; // INR or currency units per hour

    public Car(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public String getVehicleType() {
        return "CAR";
    }

    @Override
    public double getHourlyRate() {
        return HOURLY_RATE;
    }
}
