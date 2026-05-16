package com.parking.strategy;

import com.parking.model.Vehicle;

/**
 * PricingStrategy interface
 * Demonstrates the Strategy pattern and Interface usage in OOP
 */
public interface PricingStrategy {
    /**
     * Calculate parking fee for a vehicle
     * @param vehicle the vehicle that parked
     * @return the calculated fee
     */
    double calculateFee(Vehicle vehicle);
}
