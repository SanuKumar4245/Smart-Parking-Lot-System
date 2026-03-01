package repository;

import model.*;
import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Repository for managing parking tickets
 * Thread-safe for concurrent operations
 * Handles ticket storage, retrieval, and ID generation
 */
public class TicketRepository {
    private final ConcurrentHashMap<String, Ticket> activeTickets;
    private final AtomicLong ticketCounter;

    public TicketRepository() {
        this.activeTickets = new ConcurrentHashMap<>();
        this.ticketCounter = new AtomicLong(1);
    }

    /**
     * Generate a new ticket for a vehicle
     */
    public Ticket generateTicket(Vehicle vehicle, ParkingSpot spot) {
        String ticketId = "TKT-" + String.format("%06d", ticketCounter.getAndIncrement());
        Ticket ticket = new Ticket(ticketId, vehicle, spot, LocalDateTime.now());
        activeTickets.put(ticketId, ticket);
        return ticket;
    }

    /**
     * Retrieve a ticket by ID
     */
    public Ticket getTicket(String ticketId) {
        return activeTickets.get(ticketId);
    }

    /**
     * Find ticket by license plate
     */
    public Ticket findTicketByLicensePlate(String licensePlate) {
        return activeTickets.values().stream()
                .filter(ticket -> ticket.getVehicle().getLicensePlate().equalsIgnoreCase(licensePlate))
                .findFirst()
                .orElse(null);
    }

    /**
     * Remove ticket (when vehicle exits)
     */
    public Ticket removeTicket(String ticketId) {
        return activeTickets.remove(ticketId);
    }

    /**
     * Get count of active tickets
     */
    public int getActiveTicketCount() {
        return activeTickets.size();
    }
}

