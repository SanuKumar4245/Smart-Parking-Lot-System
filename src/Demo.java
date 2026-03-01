import config.ParkingLotConfig;
import factory.VehicleFactory;
import model.*;
import observer.AvailabilityDisplayListener;
import service.ParkingLot;
import util.DemoDataLoader;

/**
 * Standalone Demo - Shows the parking lot system in action without UI interaction
 *
 * This class demonstrates all features automatically:
 * - Parking vehicles
 * - Viewing availability
 * - Exiting vehicles
 * - Fee calculation
 * - Transaction history
 *
 * Usage: java Demo
 */
public class Demo {
    public static void main(String[] args) {
        printHeader("SMART PARKING LOT SYSTEM - AUTOMATED DEMO");

        // Initialize parking lot
        ParkingLotConfig config = ParkingLotConfig.createDefault();
        ParkingLot parkingLot = ParkingLot.getInstance(
            config.getName(),
            config.getNumberOfFloors(),
            config.getSpotsPerFloor()
        );

        // Register event listener
        AvailabilityDisplayListener displayListener = new AvailabilityDisplayListener();
        parkingLot.registerEventListener(displayListener);

        // Run automated demo
        runAutomatedDemo(parkingLot);

        printFooter();
    }

    private static void runAutomatedDemo(ParkingLot parkingLot) {
        // Step 1: Show empty parking lot
        printStep("STEP 1: Initial Empty Parking Lot");
        System.out.println(parkingLot.getAvailabilitySummary());
        pause();

        // Step 2: Park some vehicles
        printStep("STEP 2: Parking Vehicles");

        System.out.println("\n→ Parking a Motorcycle (License: MOTO123)...");
        Ticket ticket1 = parkVehicle(parkingLot, VehicleType.MOTORCYCLE, "MOTO123");
        if (ticket1 != null) System.out.println(ticket1);
        pause();

        System.out.println("\n→ Parking a Car (License: CAR456)...");
        Ticket ticket2 = parkVehicle(parkingLot, VehicleType.CAR, "CAR456");
        if (ticket2 != null) System.out.println(ticket2);
        pause();

        System.out.println("\n→ Parking a Bus (License: BUS789)...");
        Ticket ticket3 = parkVehicle(parkingLot, VehicleType.BUS, "BUS789");
        if (ticket3 != null) System.out.println(ticket3);
        pause();

        System.out.println("\n→ Parking more vehicles...");
        parkVehicle(parkingLot, VehicleType.CAR, "ABC123");
        parkVehicle(parkingLot, VehicleType.CAR, "XYZ789");
        parkVehicle(parkingLot, VehicleType.MOTORCYCLE, "BIKE99");
        pause();

        // Step 3: Show updated availability
        printStep("STEP 3: Updated Parking Lot Status");
        System.out.println(parkingLot.getAvailabilitySummary());
        pause();

        // Step 4: Exit a vehicle
        printStep("STEP 4: Vehicle Exit - Fee Calculation");

        if (ticket1 != null) {
            System.out.println("\n→ Exiting Motorcycle (Ticket: " + ticket1.getTicketId() + ")...");
            try {
                // Simulate some parking time
                Thread.sleep(100);
                Transaction transaction1 = parkingLot.exitVehicle(ticket1.getTicketId());
                System.out.println(transaction1);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            pause();
        }

        // Step 5: Exit by license plate
        printStep("STEP 5: Exit by License Plate");

        System.out.println("\n→ Exiting Car (License Plate: CAR456)...");
        try {
            Thread.sleep(100);
            Transaction transaction2 = parkingLot.exitVehicleByLicensePlate("CAR456");
            System.out.println(transaction2);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        pause();

        // Step 6: Load additional demo data
        printStep("STEP 6: Loading Additional Demo Data");
        DemoDataLoader.loadDemoData(parkingLot);
        pause();

        // Step 7: Final status
        printStep("STEP 7: Final Parking Lot Status");
        System.out.println(parkingLot.getAvailabilitySummary());

        // Step 8: Summary
        printStep("STEP 8: Demo Summary");
        System.out.println("\n✅ Demonstrated Features:");
        System.out.println("  ✓ Automatic spot allocation (by vehicle size)");
        System.out.println("  ✓ Multi-floor parking management");
        System.out.println("  ✓ Real-time availability tracking");
        System.out.println("  ✓ Entry/exit time recording");
        System.out.println("  ✓ Fee calculation (duration + vehicle type)");
        System.out.println("  ✓ Transaction history");
        System.out.println("  ✓ Exit by ticket ID or license plate");
        System.out.println("\n✅ Design Patterns Shown:");
        System.out.println("  ✓ Singleton (ParkingLot)");
        System.out.println("  ✓ Factory (VehicleFactory)");
        System.out.println("  ✓ Strategy (Fee & Allocation)");
        System.out.println("  ✓ Observer (Real-time updates)");
        System.out.println("  ✓ Repository (Data access)");
        System.out.println("\n✅ Thread Safety:");
        System.out.println("  ✓ ReadWriteLock for concurrent operations");
        System.out.println("  ✓ Synchronized spot assignments");
        System.out.println("  ✓ ConcurrentHashMap for data storage");
        System.out.println("  ✓ AtomicLong for ID generation");
    }

    private static Ticket parkVehicle(ParkingLot parkingLot, VehicleType type, String licensePlate) {
        try {
            Vehicle vehicle = VehicleFactory.createVehicle(type, licensePlate);
            return parkingLot.parkVehicle(vehicle);
        } catch (Exception e) {
            System.out.println("  ⚠️  " + e.getMessage());
            return null;
        }
    }

    private static void printHeader(String title) {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                                                        ║");
        System.out.println("║  " + String.format("%-52s", title) + "║");
        System.out.println("║                                                        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
    }

    private static void printStep(String step) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  " + step);
        System.out.println("=".repeat(60));
    }

    private static void printFooter() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                                                        ║");
        System.out.println("║              DEMO COMPLETED SUCCESSFULLY!              ║");
        System.out.println("║                                                        ║");
        System.out.println("║  To interact with the system, run: java Main          ║");
        System.out.println("║  To run demo mode UI, run: java Main demo             ║");
        System.out.println("║                                                        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
    }

    private static void pause() {
        try {
            Thread.sleep(1500); // 1.5 second pause for readability
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

