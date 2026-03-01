package model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a floor in the parking lot with multiple parking spots
 */
public class Floor {
    private final int floorNumber;
    private final List<ParkingSpot> spots;

    public Floor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.spots = new ArrayList<>();
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void addSpot(ParkingSpot spot) {
        spots.add(spot);
    }

    public List<ParkingSpot> getSpots() {
        return new ArrayList<>(spots);
    }

    /**
     * Get all available spots on this floor
     */
    public List<ParkingSpot> getAvailableSpots() {
        return spots.stream()
                .filter(ParkingSpot::isAvailable)
                .collect(Collectors.toList());
    }

    /**
     * Get available spots that can fit the given vehicle
     */
    public List<ParkingSpot> getAvailableSpotsForVehicle(Vehicle vehicle) {
        return spots.stream()
                .filter(spot -> spot.canFit(vehicle))
                .collect(Collectors.toList());
    }

    /**
     * Get count of available spots by size
     */
    public long getAvailableSpotCount(SpotSize size) {
        return spots.stream()
                .filter(spot -> spot.isAvailable() && spot.getSize() == size)
                .count();
    }

    /**
     * Get total count of spots by size
     */
    public long getTotalSpotCount(SpotSize size) {
        return spots.stream()
                .filter(spot -> spot.getSize() == size)
                .count();
    }

    @Override
    public String toString() {
        return String.format("Floor %d - Total: %d, Available: %d",
                floorNumber, spots.size(), getAvailableSpots().size());
    }
}

