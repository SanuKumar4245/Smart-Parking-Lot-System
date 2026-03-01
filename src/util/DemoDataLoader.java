package util;

import factory.VehicleFactory;
import model.*;
import observer.AvailabilityDisplayListener;
import service.ParkingLot;

/**
 * Demo data loader for testing and demonstration purposes
 * Pre-populates the parking lot with sample vehicles
 */
public class DemoDataLoader {

    /**
     * Load demo data into the parking lot
     * Creates sample parked vehicles and completed transactions
     */
    public static void loadDemoData(ParkingLot parkingLot) {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              LOADING DEMO DATA...                     ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");

        // Disable notifications temporarily for clean loading
        AvailabilityDisplayListener listener = new AvailabilityDisplayListener();
        listener.setEnableNotifications(false);
        parkingLot.registerEventListener(listener);

        try {
            // Park some motorcycles
            parkVehicleDemo(parkingLot, VehicleType.MOTORCYCLE, "MOTO001");
            parkVehicleDemo(parkingLot, VehicleType.MOTORCYCLE, "MOTO002");
            parkVehicleDemo(parkingLot, VehicleType.MOTORCYCLE, "BIKE123");

            // Park some cars
            parkVehicleDemo(parkingLot, VehicleType.CAR, "CAR001");
            parkVehicleDemo(parkingLot, VehicleType.CAR, "CAR002");
            parkVehicleDemo(parkingLot, VehicleType.CAR, "ABC123");
            parkVehicleDemo(parkingLot, VehicleType.CAR, "XYZ789");
            parkVehicleDemo(parkingLot, VehicleType.CAR, "TEST99");

            // Park some buses
            parkVehicleDemo(parkingLot, VehicleType.BUS, "BUS001");
            parkVehicleDemo(parkingLot, VehicleType.BUS, "BUS002");

            // Simulate some completed transactions (vehicles that already exited)
            simulateCompletedTransactions(parkingLot);

            System.out.println("✅ Demo data loaded successfully!\n");
            System.out.println("📊 Current Status:");
            System.out.println("   - 10 vehicles currently parked");
            System.out.println("   - 5 completed transactions in history");
            System.out.println("   - Multiple floors in use");
            System.out.println();

        } catch (Exception e) {
            System.out.println("⚠️  Note: Some demo vehicles may not fit (parking lot full)\n");
        }

        // Re-enable notifications
        listener.setEnableNotifications(true);
    }

    /**
     * Park a demo vehicle
     */
    private static void parkVehicleDemo(ParkingLot parkingLot, VehicleType type, String licensePlate) {
        try {
            Vehicle vehicle = VehicleFactory.createVehicle(type, licensePlate);
            Ticket ticket = parkingLot.parkVehicle(vehicle);
            System.out.println("  ✓ Parked " + type.getDisplayName() + " [" + licensePlate + "] at " +
                             ticket.getParkingSpot().getSpotId());
        } catch (Exception e) {
            // Silently skip if parking lot is full
        }
    }

    /**
     * Simulate some completed transactions
     */
    private static void simulateCompletedTransactions(ParkingLot parkingLot) {
        System.out.println("\n  Simulating completed transactions...");

        // Park and immediately exit some vehicles to create transaction history
        String[] exitedVehicles = {
            "PREV001", "PREV002", "PREV003", "PREV004", "PREV005"
        };

        VehicleType[] types = {
            VehicleType.CAR, VehicleType.MOTORCYCLE, VehicleType.CAR,
            VehicleType.BUS, VehicleType.CAR
        };

        for (int i = 0; i < exitedVehicles.length; i++) {
            try {
                Vehicle vehicle = VehicleFactory.createVehicle(types[i], exitedVehicles[i]);
                Ticket ticket = parkingLot.parkVehicle(vehicle);
                // Immediately exit to create transaction
                parkingLot.exitVehicle(ticket.getTicketId());
                System.out.println("  ✓ Completed transaction for " + types[i].getDisplayName() +
                                 " [" + exitedVehicles[i] + "]");
            } catch (Exception e) {
                // Skip if any issue
            }
        }
    }
}

