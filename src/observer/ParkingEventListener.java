package observer;

import model.Vehicle;
import model.ParkingSpot;

/**
 * Observer interface for parking events
 * Follows Observer Pattern for real-time notifications
 */
public interface ParkingEventListener {
    void onVehicleParked(Vehicle vehicle, ParkingSpot spot);
    void onVehicleExited(Vehicle vehicle, ParkingSpot spot, double fee);
    void onSpotAvailabilityChanged(ParkingSpot spot, boolean isAvailable);
}

