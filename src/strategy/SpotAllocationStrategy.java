package strategy;

import model.ParkingSpot;
import model.Vehicle;
import java.util.List;

/**
 * Strategy interface for allocating parking spots
 * Follows Strategy Pattern - allows different allocation algorithms
 */
public interface SpotAllocationStrategy {
    /**
     * Find the best available spot for the given vehicle
     * @param availableSpots List of available spots
     * @param vehicle Vehicle to park
     * @return Selected parking spot, or null if none available
     */
    ParkingSpot findSpot(List<ParkingSpot> availableSpots, Vehicle vehicle);
}

