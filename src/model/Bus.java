package model;

/**
 * Concrete implementation of Vehicle for buses
 */
public class Bus extends Vehicle {
    public Bus(String licensePlate) {
        super(licensePlate, VehicleType.BUS);
    }
}

