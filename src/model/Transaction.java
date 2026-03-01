package model;

import util.DateTimeUtil;
import java.time.LocalDateTime;
import java.time.Duration;

/**
 * Represents a completed parking transaction
 */
public class Transaction {
    private final String transactionId;
    private final Ticket ticket;
    private final LocalDateTime exitTime;
    private final double fee;
    private final long durationInMinutes;

    public Transaction(String transactionId, Ticket ticket, LocalDateTime exitTime, double fee) {
        this.transactionId = transactionId;
        this.ticket = ticket;
        this.exitTime = exitTime;
        this.fee = fee;
        this.durationInMinutes = Duration.between(ticket.getEntryTime(), exitTime).toMinutes();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public double getFee() {
        return fee;
    }

    public long getDurationInMinutes() {
        return durationInMinutes;
    }

    public long getDurationInHours() {
        return (durationInMinutes + 59) / 60; // Round up to nearest hour
    }

    @Override
    public String toString() {
        return String.format(
            "╔════════════════════════════════════════╗\n" +
            "║         PARKING RECEIPT                ║\n" +
            "╠════════════════════════════════════════╣\n" +
            "║ Transaction ID: %-22s ║\n" +
            "║ Ticket ID     : %-22s ║\n" +
            "║ Vehicle       : %-22s ║\n" +
            "║ License Plate : %-22s ║\n" +
            "║ Entry Time    : %-22s ║\n" +
            "║ Exit Time     : %-22s ║\n" +
            "║ Duration      : %-22s ║\n" +
            "║ Fee           : $%-21.2f ║\n" +
            "╚════════════════════════════════════════╝",
            transactionId,
            ticket.getTicketId(),
            ticket.getVehicle().getType().getDisplayName(),
            ticket.getVehicle().getLicensePlate(),
            DateTimeUtil.formatStandard(ticket.getEntryTime()),
            DateTimeUtil.formatStandard(exitTime),
            DateTimeUtil.formatDuration(durationInMinutes),
            fee
        );
    }
}

