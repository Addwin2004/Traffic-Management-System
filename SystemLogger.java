import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * SystemLogger thread
 * Demonstrates Multi-threading in Java
 * Simulates saving parking tickets to a file in the background
 */
public class SystemLogger extends Thread {
    private String vehicleNumber;
    private String vehicleType;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double fee;

    public SystemLogger(String vehicleNumber, String vehicleType, 
                       LocalDateTime entryTime, LocalDateTime exitTime, double fee) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.fee = fee;
    }

    @Override
    public void run() {
        try {
            // Simulate some processing time
            Thread.sleep(500);

            // Create ticket content
            StringBuilder ticket = new StringBuilder();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            ticket.append("\n=======================================\n");
            ticket.append("        PARKING TICKET GENERATED\n");
            ticket.append("=======================================\n");
            ticket.append("Vehicle Number: ").append(vehicleNumber).append("\n");
            ticket.append("Vehicle Type: ").append(vehicleType).append("\n");
            ticket.append("Entry Time: ").append(entryTime.format(formatter)).append("\n");
            ticket.append("Exit Time: ").append(exitTime.format(formatter)).append("\n");
            ticket.append("Parking Fee: ₹").append(String.format("%.2f", fee)).append("\n");
            ticket.append("=======================================\n");

            // Write to file
            try (FileWriter writer = new FileWriter("parking_tickets.log", true)) {
                writer.write(ticket.toString());
                writer.write("\n");
            }

            System.out.println("[SystemLogger] ✓ Ticket saved to parking_tickets.log");

        } catch (InterruptedException | IOException e) {
            System.err.println("[SystemLogger] Error: " + e.getMessage());
        }
    }
}
