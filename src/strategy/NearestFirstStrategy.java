package strategy;

import model.ParkingSpot;
import model.Vehicle;
import java.util.Comparator;
import java.util.List;

/**
 * Allocation strategy that prioritizes nearest available spot
 * - Prefers lower floors first
 * - Within a floor, prefers best-fit size (smallest spot that can fit vehicle)
 */
public class NearestFirstStrategy implements SpotAllocationStrategy {

    @Override
    public ParkingSpot findSpot(List<ParkingSpot> availableSpots, Vehicle vehicle) {
        return availableSpots.stream()
                .filter(spot -> spot.canFit(vehicle))
                .min(Comparator
                        .comparingInt(ParkingSpot::getFloorNumber)  // Lower floor first
                        .thenComparingInt(spot -> spot.getSize().getCapacity())  // Best fit size
                        .thenComparing(ParkingSpot::getSpotId))  // Consistent ordering
                .orElse(null);
    }
}

