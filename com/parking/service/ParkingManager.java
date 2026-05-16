package com.parking.service;

import com.parking.model.ParkingLot;
import com.parking.model.Vehicle;
import com.parking.strategy.PricingStrategy;

/**
 * ParkingManager service class
 * Orchestrates parking operations and fee calculations
 */
public class ParkingManager {
    private ParkingLot parkingLot;
    private PricingStrategy pricingStrategy;

    public ParkingManager(ParkingLot parkingLot, PricingStrategy pricingStrategy) {
        this.parkingLot = parkingLot;
        this.pricingStrategy = pricingStrategy;
    }

    /**
     * Book a vehicle in the parking lot
     * @param vehicle the vehicle to park
     * @return the slot number where vehicle was parked
     */
    public int bookVehicle(Vehicle vehicle) {
        int slotIndex = parkingLot.bookVehicle(vehicle);
        System.out.println("✓ Vehicle booked successfully!");
        System.out.println("  " + vehicle);
        System.out.println("  Slot: " + (slotIndex + 1));
        return slotIndex;
    }

    /**
     * Exit a vehicle from the parking lot and calculate fee
     * @param slotIndex the index of the slot
     * @return the calculated parking fee
     */
    public double exitVehicle(int slotIndex) {
        Vehicle vehicle = parkingLot.exitVehicle(slotIndex);
        vehicle.setExitTime(java.time.LocalDateTime.now());

        double fee = pricingStrategy.calculateFee(vehicle);

        System.out.println("\n✓ Vehicle exited successfully!");
        System.out.println("  " + vehicle);
        System.out.println("  Duration: " + vehicle.getParkingDurationMinutes() + " minutes");
        System.out.println("  Parking Fee: ₹" + String.format("%.2f", fee));

        return fee;
    }

    /**
     * Change the pricing strategy
     * @param newStrategy the new pricing strategy to use
     */
    public void setPricingStrategy(PricingStrategy newStrategy) {
        this.pricingStrategy = newStrategy;
        System.out.println("Pricing strategy updated to: " + newStrategy.getClass().getSimpleName());
    }

    /**
     * Get current parking lot status
     * @return the parking lot instance
     */
    public ParkingLot getParkingLot() {
        return parkingLot;
    }
}
