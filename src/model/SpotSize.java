package model;

/**
 * Enum representing parking spot sizes
 */
public enum SpotSize {
    SMALL(1, "Small"),      // For motorcycles
    MEDIUM(2, "Medium"),    // For cars
    LARGE(3, "Large");      // For buses

    private final int capacity;
    private final String displayName;

    SpotSize(int capacity, String displayName) {
        this.capacity = capacity;
        this.displayName = displayName;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean canFit(VehicleType vehicleType) {
        return this.capacity >= vehicleType.getSizeRequirement();
    }
}

