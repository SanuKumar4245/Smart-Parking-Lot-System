package config;

/**
 * Configuration class for parking lot settings
 * Contains all configurable parameters
 */
public class ParkingLotConfig {

    // Parking Lot Configuration
    private final String name;
    private final int numberOfFloors;
    private final int spotsPerFloor;

    // Spot Distribution (percentages)
    private final double smallSpotPercentage;
    private final double mediumSpotPercentage;
    private final double largeSpotPercentage;

    // Fee Configuration
    private final double motorcycleHourlyRate;
    private final double carHourlyRate;
    private final double busHourlyRate;
    private final int gracePeriodMinutes;

    /**
     * Constructor with default values
     */
    public ParkingLotConfig(String name, int numberOfFloors, int spotsPerFloor) {
        this.name = name;
        this.numberOfFloors = numberOfFloors;
        this.spotsPerFloor = spotsPerFloor;

        // Default distribution: 40% small, 40% medium, 20% large
        this.smallSpotPercentage = 0.4;
        this.mediumSpotPercentage = 0.4;
        this.largeSpotPercentage = 0.2;

        // Default rates
        this.motorcycleHourlyRate = 5.0;
        this.carHourlyRate = 10.0;
        this.busHourlyRate = 20.0;
        this.gracePeriodMinutes = 15;
    }

    /**
     * Full constructor with custom values
     */
    public ParkingLotConfig(String name, int numberOfFloors, int spotsPerFloor,
                           double smallSpotPercentage, double mediumSpotPercentage,
                           double largeSpotPercentage, double motorcycleRate,
                           double carRate, double busRate, int gracePeriod) {
        this.name = name;
        this.numberOfFloors = numberOfFloors;
        this.spotsPerFloor = spotsPerFloor;
        this.smallSpotPercentage = smallSpotPercentage;
        this.mediumSpotPercentage = mediumSpotPercentage;
        this.largeSpotPercentage = largeSpotPercentage;
        this.motorcycleHourlyRate = motorcycleRate;
        this.carHourlyRate = carRate;
        this.busHourlyRate = busRate;
        this.gracePeriodMinutes = gracePeriod;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public int getSpotsPerFloor() {
        return spotsPerFloor;
    }

    public double getSmallSpotPercentage() {
        return smallSpotPercentage;
    }

    public double getMediumSpotPercentage() {
        return mediumSpotPercentage;
    }

    public double getLargeSpotPercentage() {
        return largeSpotPercentage;
    }

    public double getMotorcycleHourlyRate() {
        return motorcycleHourlyRate;
    }

    public double getCarHourlyRate() {
        return carHourlyRate;
    }

    public double getBusHourlyRate() {
        return busHourlyRate;
    }

    public int getGracePeriodMinutes() {
        return gracePeriodMinutes;
    }

    /**
     * Create default configuration
     */
    public static ParkingLotConfig createDefault() {
        return new ParkingLotConfig("Downtown Parking Center", 3, 20);
    }
}

