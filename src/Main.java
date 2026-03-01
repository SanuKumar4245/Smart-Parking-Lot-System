import config.ParkingLotConfig;
import observer.AvailabilityDisplayListener;
import service.ParkingLot;
import ui.ParkingLotConsoleUI;
import util.DemoDataLoader;

/**
 * Main class - Entry point for the Smart Parking Lot System
 *
 * This system demonstrates:
 * - SOLID Principles (Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, Dependency Inversion)
 * - Design Patterns (Singleton, Factory, Strategy, Observer)
 * - Thread-safe concurrent operations
 * - Clean architecture with separation of concerns
 * - Proper package organization (repository, service, ui, util, config, model, strategy, observer, factory)
 *
 * Usage:
 * - java Main          → Start with empty parking lot
 * - java Main demo     → Start with pre-loaded demo data
 * - java Main --demo   → Start with pre-loaded demo data
 *
 * @author Smart Parking Lot System
 * @version 2.0
 */
public class Main {
    public static void main(String[] args) {
        // Load configuration (can be from file, database, or default)
        ParkingLotConfig config = ParkingLotConfig.createDefault();

        // Initialize parking lot (Singleton Pattern)
        ParkingLot parkingLot = ParkingLot.getInstance(
            config.getName(),
            config.getNumberOfFloors(),
            config.getSpotsPerFloor()
        );

        // Register event listeners (Observer Pattern)
        AvailabilityDisplayListener displayListener = new AvailabilityDisplayListener();
        parkingLot.registerEventListener(displayListener);

        // Check if demo mode is requested
        boolean demoMode = false;
        if (args.length > 0) {
            String arg = args[0].toLowerCase();
            if (arg.equals("demo") || arg.equals("--demo") || arg.equals("-d")) {
                demoMode = true;
            }
        }

        // Load demo data if requested
        if (demoMode) {
            DemoDataLoader.loadDemoData(parkingLot);

            // Show initial state
            System.out.println("════════════════════════════════════════════════════════");
            System.out.println("DEMO MODE: Pre-loaded parking lot state");
            System.out.println("════════════════════════════════════════════════════════");
            System.out.println(parkingLot.getAvailabilitySummary());
            System.out.println("\nYou can now:");
            System.out.println("  • View the current state (Option 3)");
            System.out.println("  • Park more vehicles (Option 1)");
            System.out.println("  • Exit vehicles by ticket ID or license plate (Option 2)");
            System.out.println("  • Try exiting: MOTO001, CAR001, BUS001, etc.");
            System.out.println();
        }

        // Start console UI
        ParkingLotConsoleUI consoleUI = new ParkingLotConsoleUI(parkingLot);
        consoleUI.start();
    }
}

