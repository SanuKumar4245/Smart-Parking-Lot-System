package model;

/**
 * Represents a parking spot in the parking lot
 * Maintains state of availability and current vehicle
 */
public class ParkingSpot {
    private final String spotId;
    private final int floorNumber;
    private final SpotSize size;
    private boolean isAvailable;
    private Vehicle currentVehicle;

    public ParkingSpot(String spotId, int floorNumber, SpotSize size) {
        this.spotId = spotId;
        this.floorNumber = floorNumber;
        this.size = size;
        this.isAvailable = true;
        this.currentVehicle = null;
    }

    public String getSpotId() {
        return spotId;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public SpotSize getSize() {
        return size;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    /**
     * Check if this spot can accommodate the given vehicle
     */
    public boolean canFit(Vehicle vehicle) {
        return isAvailable && size.canFit(vehicle.getType());
    }

    /**
     * Assign a vehicle to this spot
     * @return true if assignment successful, false otherwise
     */
    public synchronized boolean assignVehicle(Vehicle vehicle) {
        if (!canFit(vehicle)) {
            return false;
        }
        this.currentVehicle = vehicle;
        this.isAvailable = false;
        return true;
    }

    /**
     * Remove vehicle from this spot
     * @return the vehicle that was parked, or null if spot was already empty
     */
    public synchronized Vehicle removeVehicle() {
        Vehicle vehicle = this.currentVehicle;
        this.currentVehicle = null;
        this.isAvailable = true;
        return vehicle;
    }

    @Override
    public String toString() {
        return String.format("Spot[%s, Floor:%d, Size:%s, Available:%s]",
            spotId, floorNumber, size.getDisplayName(), isAvailable ? "Yes" : "No");
    }
}

