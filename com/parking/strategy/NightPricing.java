package com.parking.strategy;

import com.parking.model.Vehicle;
import java.time.LocalDateTime;


public class NightPricing implements PricingStrategy {
    private static final int NIGHT_START_HOUR = 22; // 10 PM
    private static final int NIGHT_END_HOUR = 6;     // 6 AM
    private static final double NIGHT_DISCOUNT = 0.5; // 50% discount

    @Override
    public double calculateFee(Vehicle vehicle) {
        if (vehicle.getExitTime() == null) {
            throw new IllegalStateException("Vehicle has not exited yet");
        }

        long durationMinutes = vehicle.getParkingDurationMinutes();
        long durationHours = (durationMinutes + 59) / 60; // Round up to nearest hour

        double baseRate = vehicle.getHourlyRate();
        
        // Check if exit time is during night hours
        LocalDateTime exitTime = vehicle.getExitTime();
        int exitHour = exitTime.getHour();
        
        if (isNightTime(exitHour)) {
            baseRate = baseRate * NIGHT_DISCOUNT;
        }

        double fee = durationHours * baseRate;
        return fee;
    }

    private boolean isNightTime(int hour) {
        return hour >= NIGHT_START_HOUR || hour < NIGHT_END_HOUR;
    }
}
