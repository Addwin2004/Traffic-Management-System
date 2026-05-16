package com.parking.strategy;

import com.parking.model.Vehicle;


public class HourlyPricing implements PricingStrategy {
    
    @Override
public double calculateFee(Vehicle vehicle) {
    if (vehicle.getExitTime() == null) {
        throw new IllegalStateException("Vehicle has not exited yet");
    }
    
    long durationMinutes = vehicle.getParkingDurationMinutes();
    
    // THE FIX: Use Math.ceil to round up, and ensure a minimum of 1 hour
    long durationHours = (long) Math.ceil(durationMinutes / 60.0);
    
    // Ensure even 0 minutes (instant exit) triggers a 1-hour charge
    if (durationHours == 0) {
        durationHours = 1;
    }
    
    double fee = durationHours * vehicle.getHourlyRate();
    return fee;
}
}
