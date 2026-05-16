package com.parking.model;


public class ParkingSlot {
    private int slotNumber;
    private Vehicle occupiedBy;
    private boolean isOccupied;

    public ParkingSlot(int slotNumber) {
        this.slotNumber = slotNumber;
        this.isOccupied = false;
        this.occupiedBy = null;
    }

    /**
     * Book the parking slot with a vehicle
     * @param vehicle the vehicle to park
     * @throws IllegalStateException if slot is already occupied
     */
    public void bookSlot(Vehicle vehicle) {
        if (isOccupied) {
            throw new IllegalStateException("Slot " + slotNumber + " is already occupied");
        }
        this.occupiedBy = vehicle;
        this.isOccupied = true;
    }

    /**
     * Vacate the parking slot
     * @return the vehicle that was parked in this slot
     */
    public Vehicle vacateSlot() {
        if (!isOccupied) {
            throw new IllegalStateException("Slot " + slotNumber + " is not occupied");
        }
        Vehicle vehicle = this.occupiedBy;
        this.occupiedBy = null;
        this.isOccupied = false;
        return vehicle;
    }

    // Getters
    public int getSlotNumber() {
        return slotNumber;
    }

    public Vehicle getOccupiedBy() {
        return occupiedBy;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    @Override
    public String toString() {
        return String.format("Slot %d: %s", slotNumber, isOccupied ? "OCCUPIED" : "AVAILABLE");
    }
}
