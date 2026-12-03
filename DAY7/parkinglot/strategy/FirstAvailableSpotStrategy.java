package strategy;

import model.ParkingFloor;
import model.ParkingSpot;
import model.Vehicle;
import java.util.List;
import java.util.Optional;

public class FirstAvailableSpotStrategy implements ParkingStrategy {

    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            for (ParkingSpot spot : floor.getSpots()) {
                if (spot.isAvailable() && spot.canFit(vehicle.getVehicleType())) {
                    return Optional.of(spot);
                }
            }
        }
        return Optional.empty();
    }
}
