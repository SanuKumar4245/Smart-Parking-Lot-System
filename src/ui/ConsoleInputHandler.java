package ui;

import java.util.Scanner;

/**
 * UI Input Handler
 * Handles all user input operations for the console UI
 */
public class ConsoleInputHandler {

    private final Scanner scanner;

    public ConsoleInputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Read menu choice
     */
    public String readMenuChoice() {
        System.out.print("Enter your choice (1-5): ");
        return scanner.nextLine().trim();
    }

    /**
     * Read vehicle type choice
     */
    public String readVehicleTypeChoice() {
        System.out.println("\nSelect vehicle type:");
        System.out.println("  1. Motorcycle");
        System.out.println("  2. Car");
        System.out.println("  3. Bus");
        System.out.print("Enter choice (1-3): ");
        return scanner.nextLine().trim();
    }

    /**
     * Read license plate
     */
    public String readLicensePlate() {
        System.out.print("Enter license plate number: ");
        return scanner.nextLine().trim();
    }

    /**
     * Read exit method choice
     */
    public String readExitMethodChoice() {
        System.out.println("\nExit by:");
        System.out.println("  1. Ticket ID");
        System.out.println("  2. License Plate");
        System.out.print("Enter choice (1-2): ");
        return scanner.nextLine().trim();
    }

    /**
     * Read ticket ID
     */
    public String readTicketId() {
        System.out.print("Enter ticket ID: ");
        return scanner.nextLine().trim();
    }

    /**
     * Close the scanner
     */
    public void close() {
        scanner.close();
    }
}

