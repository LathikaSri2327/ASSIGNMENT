package model;

import enums.SpotStatus;
import enums.SpotType;
import enums.VehicleType;

public class ParkingSpot {
    private final String spotId;
    private final SpotType spotType;
    private SpotStatus status;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.status = SpotStatus.AVAILABLE;
    }

    public boolean canFit(VehicleType vehicleType) {
        return switch (vehicleType) {
            case BIKE -> spotType == SpotType.BIKE_SPOT || spotType == SpotType.COMPACT_SPOT || spotType == SpotType.LARGE_SPOT;
            case CAR  -> spotType == SpotType.COMPACT_SPOT || spotType == SpotType.LARGE_SPOT;
            case TRUCK -> spotType == SpotType.LARGE_SPOT;
        };
    }

    public boolean isAvailable() {
        return status == SpotStatus.AVAILABLE;
    }

    public void park(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.status = SpotStatus.OCCUPIED;
    }

    public void release() {
        this.parkedVehicle = null;
        this.status = SpotStatus.AVAILABLE;
    }

    public String getSpotId()          { return spotId; }
    public SpotType getSpotType()      { return spotType; }
    public SpotStatus getStatus()      { return status; }
    public Vehicle getParkedVehicle()  { return parkedVehicle; }
}
