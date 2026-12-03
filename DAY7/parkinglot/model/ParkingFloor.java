package model;

import enums.SpotStatus;
import enums.SpotType;
import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private final int floorNumber;
    private final List<ParkingSpot> spots;

    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.spots = new ArrayList<>();
    }

    public void addSpot(ParkingSpot spot) {
        spots.add(spot);
    }

    public List<ParkingSpot> getSpots() { return spots; }
    public int getFloorNumber()         { return floorNumber; }

    public long countAvailable(SpotType type) {
        return spots.stream()
                .filter(s -> s.getSpotType() == type && s.isAvailable())
                .count();
    }

    public void displayStatus() {
        System.out.println("  Floor " + floorNumber + ":");
        for (ParkingSpot spot : spots) {
            String vehicle = spot.getStatus() == SpotStatus.OCCUPIED
                    ? " -> " + spot.getParkedVehicle().getLicensePlate()
                    : "";
            String line = String.format("    [%s] %-12s %s%s",
                    spot.getStatus() == SpotStatus.AVAILABLE ? "FREE" : "BUSY",
                    spot.getSpotId(),
                    spot.getSpotType(),
                    vehicle);
            System.out.println(line);
        }
    }
}
