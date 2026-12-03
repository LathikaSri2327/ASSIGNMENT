package factory;

import enums.VehicleType;
import model.Bike;
import model.Car;
import model.Truck;
import model.Vehicle;

public class VehicleFactory {
    private VehicleFactory() {}

    public static Vehicle create(VehicleType type, String licensePlate) {
        return switch (type) {
            case BIKE  -> new Bike(licensePlate);
            case CAR   -> new Car(licensePlate);
            case TRUCK -> new Truck(licensePlate);
        };
    }
}
