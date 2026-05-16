package com.parking.model;


public class ParkingLot {
    private ParkingSlot[] slots;
    private static final int TOTAL_SLOTS = 10;

    public ParkingLot() {
        this.slots = new ParkingSlot[TOTAL_SLOTS];
        for (int i = 0; i < TOTAL_SLOTS; i++) {
            slots[i] = new ParkingSlot(i + 1);
        }
    }

    /**
     * Find the next available slot for a vehicle
     * This demonstrates the Automatic Allocation logic
     * @return the index of the first available slot, or -1 if no slot available
     */
    public int findAvailableSlot() {
        for (int i = 0; i < slots.length; i++) {
            if (!slots[i].isOccupied()) {
                return i;
            }
        }
        return -1; // No available slot
    }

    /**
     * Book a vehicle into the parking lot
     * @param vehicle the vehicle to park
     * @return the slot number where vehicle was parked, or -1 if no slot available
     */
    public int bookVehicle(Vehicle vehicle) {
        int availableIndex = findAvailableSlot();
        if (availableIndex == -1) {
            throw new IllegalStateException("Parking lot is full!");
        }
        slots[availableIndex].bookSlot(vehicle);
        return availableIndex;
    }

    /**
     * Exit a vehicle from a specific slot
     * @param slotIndex the index of the slot
     * @return the vehicle that exited
     */
    public Vehicle exitVehicle(int slotIndex) {
        if (slotIndex < 0 || slotIndex >= slots.length) {
            throw new IllegalArgumentException("Invalid slot index");
        }
        return slots[slotIndex].vacateSlot();
    }

    /**
     * Get a specific slot
     * @param slotIndex the index of the slot
     * @return the parking slot
     */
    public ParkingSlot getSlot(int slotIndex) {
        if (slotIndex < 0 || slotIndex >= slots.length) {
            throw new IllegalArgumentException("Invalid slot index");
        }
        return slots[slotIndex];
    }

    /**
     * Get all slots
     * @return array of all parking slots
     */
    public ParkingSlot[] getAllSlots() {
        return slots;
    }

    /**
     * Get total number of slots
     * @return number of slots
     */
    public int getTotalSlots() {
        return TOTAL_SLOTS;
    }

    /**
     * Get number of occupied slots
     * @return count of occupied slots
     */
    public int getOccupiedCount() {
        int count = 0;
        for (ParkingSlot slot : slots) {
            if (slot.isOccupied()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Get number of available slots
     * @return count of available slots
     */
    public int getAvailableCount() {
        return TOTAL_SLOTS - getOccupiedCount();
    }

    /**
     * Display the current status of all parking slots
     */
    public void displayStatus() {
        System.out.println("\n=== PARKING LOT STATUS ===");
        System.out.println("Total Slots: " + TOTAL_SLOTS);
        System.out.println("Occupied: " + getOccupiedCount());
        System.out.println("Available: " + getAvailableCount());
        System.out.println("------------------------");
        for (ParkingSlot slot : slots) {
            if (slot.isOccupied()) {
                System.out.println(slot + " -> " + slot.getOccupiedBy());
            } else {
                System.out.println(slot);
            }
        }
        System.out.println("========================\n");
    }
}
