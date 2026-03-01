package factory;

import model.*;

/**
 * Factory class for creating vehicle instances
 * Follows Factory Pattern for object creation
 */
public class VehicleFactory {

    /**
     * Create a vehicle instance based on type
     * @param type Vehicle type
     * @param licensePlate License plate number
     * @return Vehicle instance
     * @throws IllegalArgumentException if type is invalid
     */
    public static Vehicle createVehicle(VehicleType type, String licensePlate) {
        switch (type) {
            case MOTORCYCLE:
                return new Motorcycle(licensePlate);
            case CAR:
                return new Car(licensePlate);
            case BUS:
                return new Bus(licensePlate);
            default:
                throw new IllegalArgumentException("Invalid vehicle type: " + type);
        }
    }

    /**
     * Create a vehicle instance from string type
     * @param typeString Type as string (case insensitive)
     * @param licensePlate License plate number
     * @return Vehicle instance
     * @throws IllegalArgumentException if type string is invalid
     */
    public static Vehicle createVehicle(String typeString, String licensePlate) {
        try {
            VehicleType type = VehicleType.valueOf(typeString.toUpperCase());
            return createVehicle(type, licensePlate);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid vehicle type: " + typeString +
                ". Valid types: MOTORCYCLE, CAR, BUS");
        }
    }
}

