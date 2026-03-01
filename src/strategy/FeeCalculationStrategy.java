package strategy;

import model.VehicleType;

/**
 * Strategy interface for calculating parking fees
 * Follows Strategy Pattern - allows different fee calculation algorithms
 */
public interface FeeCalculationStrategy {
    /**
     * Calculate parking fee based on vehicle type and duration
     * @param vehicleType Type of vehicle
     * @param durationInMinutes Duration parked in minutes
     * @return Fee amount
     */
    double calculateFee(VehicleType vehicleType, long durationInMinutes);
}

