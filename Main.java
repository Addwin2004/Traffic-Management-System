import com.parking.model.*;
import com.parking.service.ParkingManager;
import com.parking.strategy.*;

/**
 * Main class - Demonstrates the Smart Parking System
 * Shows all OOP concepts in action
 * Can be run from terminal to demonstrate backend logic
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║   SMART PARKING SYSTEM - DEMO       ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // Initialize the parking lot
        ParkingLot parkingLot = new ParkingLot();
        
        // Initialize with Hourly Pricing strategy
        PricingStrategy hourlyPricing = new HourlyPricing();
        ParkingManager manager = new ParkingManager(parkingLot, hourlyPricing);

        try {
            // Demo 1: Book a Car
            System.out.println("--- DEMO 1: Booking a Car ---");
            Vehicle car1 = new Car("AB-12-CD-1234");
            int carSlot = manager.bookVehicle(car1);
            parkingLot.displayStatus();

            // Demo 2: Book a Bike
            System.out.println("--- DEMO 2: Booking a Bike ---");
            Vehicle bike1 = new Bike("EF-45-GH-5678");
            int bikeSlot = manager.bookVehicle(bike1);
            parkingLot.displayStatus();

            // Demo 3: Book a Truck
            System.out.println("--- DEMO 3: Booking a Truck ---");
            Vehicle truck1 = new Truck("IJ-78-KL-9012");
            int truckSlot = manager.bookVehicle(truck1);
            parkingLot.displayStatus();

            // Simulate parking duration with sleep
            System.out.println("--- Simulating parking time (3 seconds) ---");
            Thread.sleep(3000);

            // Demo 4: Exit the Car and calculate fee
            System.out.println("\n--- DEMO 4: Car Exit with Hourly Pricing ---");
            double carFee = manager.exitVehicle(carSlot);
            
            // Log the ticket in background thread
            SystemLogger logger1 = new SystemLogger(
                car1.getVehicleNumber(),
                car1.getVehicleType(),
                car1.getEntryTime(),
                car1.getExitTime(),
                carFee
            );
            logger1.start();
            logger1.join(); // Wait for logger thread to complete

            parkingLot.displayStatus();

            // Demo 5: Switch to Night Pricing and exit Bike
            System.out.println("--- DEMO 5: Switching to Night Pricing ---");
            PricingStrategy nightPricing = new NightPricing();
            manager.setPricingStrategy(nightPricing);
            
            double bikeFee = manager.exitVehicle(bikeSlot);
            
            SystemLogger logger2 = new SystemLogger(
                bike1.getVehicleNumber(),
                bike1.getVehicleType(),
                bike1.getEntryTime(),
                bike1.getExitTime(),
                bikeFee
            );
            logger2.start();
            logger2.join();

            parkingLot.displayStatus();

            // Demo 6: Exit Truck
            System.out.println("--- DEMO 6: Truck Exit ---");
            double truckFee = manager.exitVehicle(truckSlot);
            
            SystemLogger logger3 = new SystemLogger(
                truck1.getVehicleNumber(),
                truck1.getVehicleType(),
                truck1.getEntryTime(),
                truck1.getExitTime(),
                truckFee
            );
            logger3.start();
            logger3.join();

            parkingLot.displayStatus();

            // Demo 7: Try to book multiple vehicles
            System.out.println("--- DEMO 7: Booking Multiple Vehicles ---");
            Vehicle car2 = new Car("MN-34-OP-3456");
            Vehicle bike2 = new Bike("QR-56-ST-7890");
            Vehicle truck2 = new Truck("UV-78-WX-2345");

            manager.bookVehicle(car2);
            manager.bookVehicle(bike2);
            manager.bookVehicle(truck2);
            parkingLot.displayStatus();

            // Demo 8: Validation - Try invalid vehicle number
            System.out.println("--- DEMO 8: Vehicle Number Validation ---");
            try {
                Vehicle invalidCar = new Car("INVALID-NUMBER");
            } catch (IllegalArgumentException e) {
                System.out.println("✓ Validation caught: " + e.getMessage());
            }

            // Demo 9: Try to book more vehicles (parking full)
            System.out.println("--- DEMO 9: Parking Lot Full Scenario ---");
            try {
                Vehicle anotherCar = new Car("YZ-90-AB-6789");
                manager.bookVehicle(anotherCar);
            } catch (IllegalStateException e) {
                System.out.println("✓ Exception caught: " + e.getMessage());
                parkingLot.displayStatus();
            }

            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║        DEMO COMPLETED SUCCESSFULLY   ║");
            System.out.println("╚══════════════════════════════════════╝\n");

        } catch (Exception e) {
            System.err.println("Error during demo: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
