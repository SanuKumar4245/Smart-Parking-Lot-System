package model;

import util.DateTimeUtil;
import java.time.LocalDateTime;

/**
 * Represents a parking ticket issued when a vehicle enters
 */
public class Ticket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final LocalDateTime entryTime;

    public Ticket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot, LocalDateTime entryTime) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = entryTime;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    @Override
    public String toString() {
        return String.format(
            "╔════════════════════════════════════════╗\n" +
            "║         PARKING TICKET                 ║\n" +
            "╠════════════════════════════════════════╣\n" +
            "║ Ticket ID    : %-23s ║\n" +
            "║ Vehicle      : %-23s ║\n" +
            "║ License Plate: %-23s ║\n" +
            "║ Spot         : %-23s ║\n" +
            "║ Floor        : %-23d ║\n" +
            "║ Entry Time   : %-23s ║\n" +
            "╚════════════════════════════════════════╝",
            ticketId,
            vehicle.getType().getDisplayName(),
            vehicle.getLicensePlate(),
            parkingSpot.getSpotId(),
            parkingSpot.getFloorNumber(),
            DateTimeUtil.formatStandard(entryTime)
        );
    }
}

