package util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for date and time formatting
 */
public class DateTimeUtil {

    private static final DateTimeFormatter STANDARD_FORMATTER =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Format LocalDateTime to standard string format
     */
    public static String formatStandard(LocalDateTime dateTime) {
        return dateTime.format(STANDARD_FORMATTER);
    }

    /**
     * Format duration in minutes to readable string
     */
    public static String formatDuration(long minutes) {
        long hours = minutes / 60;
        long mins = minutes % 60;
        return hours + "h " + mins + "m";
    }
}

