package strategy;

import model.VehicleType;

/**
 * Hourly fee calculation strategy with different rates per vehicle type
 * Implements progressive pricing: first hour + additional hours
 */
public class HourlyFeeCalculationStrategy implements FeeCalculationStrategy {
    private static final double MOTORCYCLE_HOURLY_RATE = 5.0;
    private static final double CAR_HOURLY_RATE = 10.0;
    private static final double BUS_HOURLY_RATE = 20.0;
    private static final long GRACE_PERIOD_MINUTES = 15;

    @Override
    public double calculateFee(VehicleType vehicleType, long durationInMinutes) {
        // Grace period - no charge if less than 15 minutes
        if (durationInMinutes <= GRACE_PERIOD_MINUTES) {
            return 0.0;
        }

        // Round up to nearest hour for billing
        long hours = (durationInMinutes + 59) / 60;

        double hourlyRate = getHourlyRate(vehicleType);
        return hourlyRate * hours;
    }

    private double getHourlyRate(VehicleType vehicleType) {
        switch (vehicleType) {
            case MOTORCYCLE:
                return MOTORCYCLE_HOURLY_RATE;
            case CAR:
                return CAR_HOURLY_RATE;
            case BUS:
                return BUS_HOURLY_RATE;
            default:
                return CAR_HOURLY_RATE;
        }
    }

    public String getRateInfo() {
        return String.format(
            "Hourly Rates:\n" +
            "  Motorcycle: $%.2f/hour\n" +
            "  Car:        $%.2f/hour\n" +
            "  Bus:        $%.2f/hour\n" +
            "  Grace Period: %d minutes (Free)",
            MOTORCYCLE_HOURLY_RATE, CAR_HOURLY_RATE, BUS_HOURLY_RATE, GRACE_PERIOD_MINUTES
        );
    }
}

