package service;

import model.*;
import strategy.*;
import observer.*;
import repository.*;
import config.ParkingLotConfig;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Main parking lot service - Singleton pattern
 * Manages floors, spots, tickets, and transactions
 * Thread-safe using ReadWriteLock for concurrent operations
 */
public class ParkingLot {
    private static ParkingLot instance;
    private final List<Floor> floors;
    private final TicketRepository ticketRepository;
    private final TransactionRepository transactionRepository;
    private final SpotAllocationStrategy allocationStrategy;
    private final FeeCalculationStrategy feeCalculationStrategy;
    private final List<ParkingEventListener> eventListeners;
    private final ReadWriteLock lock;
    private final String name;

    private ParkingLot(String name, int numberOfFloors, int spotsPerFloor) {
        this.name = name;
        this.floors = new ArrayList<>();
        this.ticketRepository = new TicketRepository();
        this.transactionRepository = new TransactionRepository();
        this.allocationStrategy = new NearestFirstStrategy();
        this.feeCalculationStrategy = new HourlyFeeCalculationStrategy();
        this.eventListeners = new ArrayList<>();
        this.lock = new ReentrantReadWriteLock();

        initializeFloors(numberOfFloors, spotsPerFloor);
    }

    /**
     * Get singleton instance - Singleton Pattern
     */
    public static synchronized ParkingLot getInstance(String name, int numberOfFloors, int spotsPerFloor) {
        if (instance == null) {
            instance = new ParkingLot(name, numberOfFloors, spotsPerFloor);
        }
        return instance;
    }

    public static ParkingLot getInstance() {
        if (instance == null) {
            throw new IllegalStateException("ParkingLot not initialized. Call getInstance with parameters first.");
        }
        return instance;
    }

    /**
     * Initialize floors with parking spots
     */
    private void initializeFloors(int numberOfFloors, int spotsPerFloor) {
        for (int i = 1; i <= numberOfFloors; i++) {
            Floor floor = new Floor(i);

            // Distribution: 40% small, 40% medium, 20% large spots
            int smallSpots = (int) (spotsPerFloor * 0.4);
            int mediumSpots = (int) (spotsPerFloor * 0.4);
            int largeSpots = spotsPerFloor - smallSpots - mediumSpots;

            int spotNumber = 1;

            // Add small spots
            for (int j = 0; j < smallSpots; j++) {
                String spotId = String.format("F%d-S%03d", i, spotNumber++);
                floor.addSpot(new ParkingSpot(spotId, i, SpotSize.SMALL));
            }

            // Add medium spots
            for (int j = 0; j < mediumSpots; j++) {
                String spotId = String.format("F%d-M%03d", i, spotNumber++);
                floor.addSpot(new ParkingSpot(spotId, i, SpotSize.MEDIUM));
            }

            // Add large spots
            for (int j = 0; j < largeSpots; j++) {
                String spotId = String.format("F%d-L%03d", i, spotNumber++);
                floor.addSpot(new ParkingSpot(spotId, i, SpotSize.LARGE));
            }

            floors.add(floor);
        }
    }

    /**
     * Register event listener - Observer Pattern
     */
    public void registerEventListener(ParkingEventListener listener) {
        eventListeners.add(listener);
    }

    /**
     * Park a vehicle - main entry point
     */
    public Ticket parkVehicle(Vehicle vehicle) {
        lock.writeLock().lock();
        try {
            // Check if vehicle already parked
            Ticket existingTicket = ticketRepository.findTicketByLicensePlate(vehicle.getLicensePlate());
            if (existingTicket != null) {
                throw new IllegalStateException("Vehicle " + vehicle.getLicensePlate() + " is already parked!");
            }

            // Find available spot
            ParkingSpot spot = findAvailableSpot(vehicle);
            if (spot == null) {
                throw new IllegalStateException("No available parking spot for " + vehicle.getType().getDisplayName());
            }

            // Assign vehicle to spot
            spot.assignVehicle(vehicle);

            // Generate ticket
            Ticket ticket = ticketRepository.generateTicket(vehicle, spot);

            // Notify listeners
            notifyVehicleParked(vehicle, spot);

            return ticket;
        } finally {
            lock.writeLock().unlock();
        }
    }

    /**
     * Exit vehicle from parking lot
     */
    public Transaction exitVehicle(String ticketId) {
        lock.writeLock().lock();
        try {
            // Get and remove ticket
            Ticket ticket = ticketRepository.removeTicket(ticketId);
            if (ticket == null) {
                throw new IllegalArgumentException("Invalid ticket ID: " + ticketId);
            }

            // Calculate duration and fee
            LocalDateTime exitTime = LocalDateTime.now();
            long durationInMinutes = Duration.between(ticket.getEntryTime(), exitTime).toMinutes();
            double fee = feeCalculationStrategy.calculateFee(ticket.getVehicle().getType(), durationInMinutes);

            // Remove vehicle from spot
            ParkingSpot spot = ticket.getParkingSpot();
            spot.removeVehicle();

            // Create transaction
            String transactionId = transactionRepository.generateTransactionId();
            Transaction transaction = new Transaction(transactionId, ticket, exitTime, fee);
            transactionRepository.saveTransaction(transaction);

            // Notify listeners
            notifyVehicleExited(ticket.getVehicle(), spot, fee);

            return transaction;
        } finally {
            lock.writeLock().unlock();
        }
    }

    /**
     * Exit vehicle by license plate
     */
    public Transaction exitVehicleByLicensePlate(String licensePlate) {
        Ticket ticket = ticketRepository.findTicketByLicensePlate(licensePlate);
        if (ticket == null) {
            throw new IllegalArgumentException("No vehicle found with license plate: " + licensePlate);
        }
        return exitVehicle(ticket.getTicketId());
    }

    /**
     * Find available spot using allocation strategy
     */
    private ParkingSpot findAvailableSpot(Vehicle vehicle) {
        List<ParkingSpot> allAvailableSpots = new ArrayList<>();
        for (Floor floor : floors) {
            allAvailableSpots.addAll(floor.getAvailableSpotsForVehicle(vehicle));
        }
        return allocationStrategy.findSpot(allAvailableSpots, vehicle);
    }

    /**
     * Get availability summary
     */
    public String getAvailabilitySummary() {
        lock.readLock().lock();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("\n╔════════════════════════════════════════════════════════╗\n");
            sb.append(String.format("║  %-50s  ║\n", name + " - Availability"));
            sb.append("╠════════════════════════════════════════════════════════╣\n");

            for (Floor floor : floors) {
                long smallAvail = floor.getAvailableSpotCount(SpotSize.SMALL);
                long smallTotal = floor.getTotalSpotCount(SpotSize.SMALL);
                long mediumAvail = floor.getAvailableSpotCount(SpotSize.MEDIUM);
                long mediumTotal = floor.getTotalSpotCount(SpotSize.MEDIUM);
                long largeAvail = floor.getAvailableSpotCount(SpotSize.LARGE);
                long largeTotal = floor.getTotalSpotCount(SpotSize.LARGE);

                sb.append(String.format("║  Floor %d:                                             ║\n", floor.getFloorNumber()));
                sb.append(String.format("║    Small  (Motorcycle): %2d/%2d available            ║\n", smallAvail, smallTotal));
                sb.append(String.format("║    Medium (Car):        %2d/%2d available            ║\n", mediumAvail, mediumTotal));
                sb.append(String.format("║    Large  (Bus):        %2d/%2d available            ║\n", largeAvail, largeTotal));
            }

            sb.append("╠════════════════════════════════════════════════════════╣\n");
            sb.append(String.format("║  Total Vehicles Parked: %-27d  ║\n", ticketRepository.getActiveTicketCount()));
            sb.append(String.format("║  Total Transactions:    %-27d  ║\n", transactionRepository.getTransactionCount()));
            sb.append(String.format("║  Total Revenue:         $%-26.2f  ║\n", transactionRepository.getTotalRevenue()));
            sb.append("╚════════════════════════════════════════════════════════╝\n");

            return sb.toString();
        } finally {
            lock.readLock().unlock();
        }
    }

    /**
     * Get fee calculation strategy (for displaying rates)
     */
    public FeeCalculationStrategy getFeeCalculationStrategy() {
        return feeCalculationStrategy;
    }

    // Observer notification methods
    private void notifyVehicleParked(Vehicle vehicle, ParkingSpot spot) {
        for (ParkingEventListener listener : eventListeners) {
            listener.onVehicleParked(vehicle, spot);
        }
    }

    private void notifyVehicleExited(Vehicle vehicle, ParkingSpot spot, double fee) {
        for (ParkingEventListener listener : eventListeners) {
            listener.onVehicleExited(vehicle, spot, fee);
        }
    }

    public String getName() {
        return name;
    }
}

