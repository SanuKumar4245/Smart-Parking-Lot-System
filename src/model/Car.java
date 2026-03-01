package model;

/**
 * Concrete implementation of Vehicle for cars
 */
public class Car extends Vehicle {
    public Car(String licensePlate) {
        super(licensePlate, VehicleType.CAR);
    }
}

