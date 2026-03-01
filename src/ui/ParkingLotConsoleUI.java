package ui;

import factory.VehicleFactory;
import model.*;
import service.ParkingLot;
import strategy.HourlyFeeCalculationStrategy;

import java.util.Scanner;

/**
 * Console-based user interface for the parking lot system
 * Provides interactive menu for all operations
 */
public class ParkingLotConsoleUI {
    private final ParkingLot parkingLot;
    private final ConsoleInputHandler inputHandler;
    private final Scanner scanner;

    public ParkingLotConsoleUI(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
        this.scanner = new Scanner(System.in);
        this.inputHandler = new ConsoleInputHandler(scanner);
    }

    /**
     * Start the interactive UI
     */
    public void start() {
        System.out.println(ConsoleFormatter.formatWelcome(parkingLot.getName()));

        boolean running = true;
        while (running) {
            System.out.println(ConsoleFormatter.formatMainMenu());
            String choice = inputHandler.readMenuChoice();

            try {
                switch (choice) {
                    case "1":
                        handleParkVehicle();
                        break;
                    case "2":
                        handleExitVehicle();
                        break;
                    case "3":
                        handleViewAvailability();
                        break;
                    case "4":
                        handleViewRates();
                        break;
                    case "5":
                        running = false;
                        System.out.println(ConsoleFormatter.formatGoodbye());
                        break;
                    default:
                        System.out.println(ConsoleFormatter.formatError("Invalid option. Please try again.\n"));
                }
            } catch (Exception e) {
                System.out.println(ConsoleFormatter.formatError(e.getMessage() + "\n"));
            }
        }

        inputHandler.close();
    }

    private void printWelcome() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                                                        ║");
        System.out.println("║        SMART PARKING LOT MANAGEMENT SYSTEM             ║");
        System.out.println("║                                                        ║");
        System.out.println("║        Welcome to " + String.format("%-34s", parkingLot.getName()) + " ║");
        System.out.println("║                                                        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
    }

    private void printMenu() {
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│                    MAIN MENU                           │");
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.println("│  1. Park Vehicle                                       │");
        System.out.println("│  2. Exit Vehicle                                       │");
        System.out.println("│  3. View Availability                                  │");
        System.out.println("│  4. View Parking Rates                                 │");
        System.out.println("│  5. Exit System                                        │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.print("Enter your choice (1-5): ");
    }

    private void handleParkVehicle() {
        System.out.println("\n┌────── PARK VEHICLE ──────┐");

        // Get vehicle type
        String typeChoice = inputHandler.readVehicleTypeChoice();

        VehicleType vehicleType;
        switch (typeChoice) {
            case "1":
                vehicleType = VehicleType.MOTORCYCLE;
                break;
            case "2":
                vehicleType = VehicleType.CAR;
                break;
            case "3":
                vehicleType = VehicleType.BUS;
                break;
            default:
                System.out.println(ConsoleFormatter.formatError("Invalid vehicle type.\n"));
                return;
        }

        // Get license plate
        String licensePlate = inputHandler.readLicensePlate();

        if (licensePlate.isEmpty()) {
            System.out.println(ConsoleFormatter.formatError("License plate cannot be empty.\n"));
            return;
        }

        // Create vehicle and park
        try {
            Vehicle vehicle = VehicleFactory.createVehicle(vehicleType, licensePlate);
            Ticket ticket = parkingLot.parkVehicle(vehicle);
            System.out.println("\n" + ConsoleFormatter.formatSuccess("Vehicle parked successfully!\n"));
            System.out.println(ConsoleFormatter.formatTicket(ticket));
            System.out.println();
        } catch (IllegalStateException e) {
            System.out.println(ConsoleFormatter.formatError(e.getMessage() + "\n"));
        }
    }

    private void handleExitVehicle() {
        System.out.println("\n┌────── EXIT VEHICLE ──────┐");

        String choice = inputHandler.readExitMethodChoice();

        try {
            Transaction transaction;

            if (choice.equals("1")) {
                String ticketId = inputHandler.readTicketId();
                transaction = parkingLot.exitVehicle(ticketId);
            } else if (choice.equals("2")) {
                String licensePlate = inputHandler.readLicensePlate();
                transaction = parkingLot.exitVehicleByLicensePlate(licensePlate);
            } else {
                System.out.println(ConsoleFormatter.formatError("Invalid choice.\n"));
                return;
            }

            System.out.println("\n" + ConsoleFormatter.formatSuccess("Vehicle exited successfully!\n"));
            System.out.println(ConsoleFormatter.formatReceipt(transaction));
            System.out.println();
        } catch (IllegalArgumentException e) {
            System.out.println(ConsoleFormatter.formatError(e.getMessage() + "\n"));
        }
    }

    private void handleViewAvailability() {
        System.out.println(parkingLot.getAvailabilitySummary());
    }

    private void handleViewRates() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                  PARKING RATES                         ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");

        if (parkingLot.getFeeCalculationStrategy() instanceof HourlyFeeCalculationStrategy) {
            HourlyFeeCalculationStrategy strategy = (HourlyFeeCalculationStrategy) parkingLot.getFeeCalculationStrategy();
            String[] lines = strategy.getRateInfo().split("\n");
            for (String line : lines) {
                System.out.println("║  " + String.format("%-52s", line) + "║");
            }
        }

        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  Note: Fees are rounded up to the nearest hour        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
    }
}

