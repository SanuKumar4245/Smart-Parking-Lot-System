package model;

/**
 * Enum representing different types of vehicles supported by the parking system
 */
public enum VehicleType {
    MOTORCYCLE(1, "Motorcycle"),
    CAR(2, "Car"),
    BUS(3, "Bus");

    private final int sizeRequirement;
    private final String displayName;

    VehicleType(int sizeRequirement, String displayName) {
        this.sizeRequirement = sizeRequirement;
        this.displayName = displayName;
    }

    public int getSizeRequirement() {
        return sizeRequirement;
    }

    public String getDisplayName() {
        return displayName;
    }
}

