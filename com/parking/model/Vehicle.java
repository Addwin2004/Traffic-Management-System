package com.parking.model;

import java.time.LocalDateTime;
import java.util.regex.Pattern;


public abstract class Vehicle {
    private static final String VEHICLE_PATTERN = "^[A-Z]{2}-\\d{2}-[A-Z]{2}-\\d{4}$";
    private static final Pattern pattern = Pattern.compile(VEHICLE_PATTERN);

    protected String vehicleNumber;
    protected LocalDateTime entryTime;
    protected LocalDateTime exitTime;

    /**
     * Constructor with vehicle number validation
     * @param vehicleNumber must follow pattern: AA-00-AA-0000
     * @throws IllegalArgumentException if vehicle number format is invalid
     */
    public Vehicle(String vehicleNumber) {
        if (!isValidVehicleNumber(vehicleNumber)) {
            throw new IllegalArgumentException(
                "Invalid vehicle number format. Expected format: AA-00-AA-0000"
            );
        }
        this.vehicleNumber = vehicleNumber;
        this.entryTime = LocalDateTime.now();
    }

    /**
     * Validates vehicle number against the required pattern
     * @param vehicleNumber the number to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidVehicleNumber(String vehicleNumber) {
        return vehicleNumber != null && pattern.matcher(vehicleNumber).matches();
    }

   
    public abstract String getVehicleType();

   
    public abstract double getHourlyRate();

    // Getters and Setters
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public long getParkingDurationMinutes() {
        if (exitTime == null) {
            return 0;
        }
        return java.time.temporal.ChronoUnit.MINUTES.between(entryTime, exitTime);
    }

    @Override
    public String toString() {
        return String.format("[%s] Vehicle: %s | Entry: %s", 
            getVehicleType(), vehicleNumber, entryTime);
    }
}
