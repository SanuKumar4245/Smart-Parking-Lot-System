package ui;

import model.*;
import util.DateTimeUtil;

/**
 * UI Output Formatter
 * Handles all formatted output for the console UI
 */
public class ConsoleFormatter {

    // Box drawing characters
    private static final String BOX_TOP = "╔════════════════════════════════════════╗";
    private static final String BOX_BOTTOM = "╚════════════════════════════════════════╝";
    private static final String BOX_SEPARATOR = "╠════════════════════════════════════════╣";
    private static final String BOX_SIDE = "║";

    /**
     * Format ticket for display
     */
    public static String formatTicket(Ticket ticket) {
        StringBuilder sb = new StringBuilder();
        sb.append(BOX_TOP).append("\n");
        sb.append(BOX_SIDE).append("         PARKING TICKET                 ").append(BOX_SIDE).append("\n");
        sb.append(BOX_SEPARATOR).append("\n");
        sb.append(formatLine("Ticket ID", ticket.getTicketId()));
        sb.append(formatLine("Vehicle", ticket.getVehicle().getType().getDisplayName()));
        sb.append(formatLine("License Plate", ticket.getVehicle().getLicensePlate()));
        sb.append(formatLine("Spot", ticket.getParkingSpot().getSpotId()));
        sb.append(formatLine("Floor", String.valueOf(ticket.getParkingSpot().getFloorNumber())));
        sb.append(formatLine("Entry Time", DateTimeUtil.formatStandard(ticket.getEntryTime())));
        sb.append(BOX_BOTTOM);
        return sb.toString();
    }

    /**
     * Format transaction receipt for display
     */
    public static String formatReceipt(Transaction transaction) {
        StringBuilder sb = new StringBuilder();
        sb.append(BOX_TOP).append("\n");
        sb.append(BOX_SIDE).append("         PARKING RECEIPT                ").append(BOX_SIDE).append("\n");
        sb.append(BOX_SEPARATOR).append("\n");
        sb.append(formatLine("Transaction ID", transaction.getTransactionId()));
        sb.append(formatLine("Ticket ID", transaction.getTicket().getTicketId()));
        sb.append(formatLine("Vehicle", transaction.getTicket().getVehicle().getType().getDisplayName()));
        sb.append(formatLine("License Plate", transaction.getTicket().getVehicle().getLicensePlate()));
        sb.append(formatLine("Entry Time", DateTimeUtil.formatStandard(transaction.getTicket().getEntryTime())));
        sb.append(formatLine("Exit Time", DateTimeUtil.formatStandard(transaction.getExitTime())));
        sb.append(formatLine("Duration", DateTimeUtil.formatDuration(transaction.getDurationInMinutes())));
        sb.append(formatLine("Fee", String.format("$%.2f", transaction.getFee())));
        sb.append(BOX_BOTTOM);
        return sb.toString();
    }

    /**
     * Format a line with label and value
     */
    private static String formatLine(String label, String value) {
        return String.format("%s %-13s : %-23s %s\n", BOX_SIDE, label, value, BOX_SIDE);
    }

    /**
     * Format welcome message
     */
    public static String formatWelcome(String parkingLotName) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔════════════════════════════════════════════════════════╗\n");
        sb.append("║                                                        ║\n");
        sb.append("║        SMART PARKING LOT MANAGEMENT SYSTEM             ║\n");
        sb.append("║                                                        ║\n");
        sb.append(String.format("║        Welcome to %-34s ║\n", parkingLotName));
        sb.append("║                                                        ║\n");
        sb.append("╚════════════════════════════════════════════════════════╝\n");
        return sb.toString();
    }

    /**
     * Format main menu
     */
    public static String formatMainMenu() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n┌────────────────────────────────────────────────────────┐\n");
        sb.append("│                    MAIN MENU                           │\n");
        sb.append("├────────────────────────────────────────────────────────┤\n");
        sb.append("│  1. Park Vehicle                                       │\n");
        sb.append("│  2. Exit Vehicle                                       │\n");
        sb.append("│  3. View Availability                                  │\n");
        sb.append("│  4. View Parking Rates                                 │\n");
        sb.append("│  5. Exit System                                        │\n");
        sb.append("└────────────────────────────────────────────────────────┘\n");
        return sb.toString();
    }

    /**
     * Format goodbye message
     */
    public static String formatGoodbye() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔════════════════════════════════════════════════════════╗\n");
        sb.append("║                                                        ║\n");
        sb.append("║         Thank you for using our parking system!        ║\n");
        sb.append("║                   Drive safely!                        ║\n");
        sb.append("║                                                        ║\n");
        sb.append("╚════════════════════════════════════════════════════════╝\n");
        return sb.toString();
    }

    /**
     * Format success message
     */
    public static String formatSuccess(String message) {
        return "✓ " + message;
    }

    /**
     * Format error message
     */
    public static String formatError(String message) {
        return "❌ " + message;
    }
}

