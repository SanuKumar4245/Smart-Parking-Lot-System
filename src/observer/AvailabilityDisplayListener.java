package observer;

import model.Vehicle;
import model.ParkingSpot;

/**
 * Concrete observer that displays availability updates
 */
public class AvailabilityDisplayListener implements ParkingEventListener {
    private boolean enableNotifications = true;

    public void setEnableNotifications(boolean enable) {
        this.enableNotifications = enable;
    }

    @Override
    public void onVehicleParked(Vehicle vehicle, ParkingSpot spot) {
        if (enableNotifications) {
            System.out.println("✓ " + vehicle + " parked at " + spot.getSpotId() + " (Floor " + spot.getFloorNumber() + ")");
        }
    }

    @Override
    public void onVehicleExited(Vehicle vehicle, ParkingSpot spot, double fee) {
        if (enableNotifications) {
            System.out.println("✓ " + vehicle + " exited from " + spot.getSpotId() + " (Fee: $" + String.format("%.2f", fee) + ")");
        }
    }

    @Override
    public void onSpotAvailabilityChanged(ParkingSpot spot, boolean isAvailable) {
        // Can be used for real-time dashboard updates
        // Currently silent to avoid spam
    }
}

