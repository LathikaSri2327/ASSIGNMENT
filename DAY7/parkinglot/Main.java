import enums.SpotType;
import enums.VehicleType;
import factory.VehicleFactory;
import model.ParkingFloor;
import model.ParkingSpot;
import model.Vehicle;
import service.ParkingLot;
import service.ParkingService;
import service.PaymentService;
import strategy.FirstAvailableSpotStrategy;
import strategy.HourlyPricingStrategy;

public class Main {

    public static void main(String[] args) {

        // ── Bootstrap ──────────────────────────────────────────────
        ParkingLot lot = ParkingLot.getInstance("City Center Parking");

        // ── Add Floors ─────────────────────────────────────────────
        lot.addFloor(new ParkingFloor(1));
        lot.addFloor(new ParkingFloor(2));

        // ── Add Spots – Floor 1 ────────────────────────────────────
        lot.addSpot(1, new ParkingSpot("B101", SpotType.BIKE_SPOT));
        lot.addSpot(1, new ParkingSpot("B102", SpotType.BIKE_SPOT));
        lot.addSpot(1, new ParkingSpot("C101", SpotType.COMPACT_SPOT));
        lot.addSpot(1, new ParkingSpot("C102", SpotType.COMPACT_SPOT));
        lot.addSpot(1, new ParkingSpot("L101", SpotType.LARGE_SPOT));

        // ── Add Spots – Floor 2 ────────────────────────────────────
        lot.addSpot(2, new ParkingSpot("B201", SpotType.BIKE_SPOT));
        lot.addSpot(2, new ParkingSpot("C201", SpotType.COMPACT_SPOT));
        lot.addSpot(2, new ParkingSpot("L201", SpotType.LARGE_SPOT));
        lot.addSpot(2, new ParkingSpot("L202", SpotType.LARGE_SPOT));

        // ── Services ───────────────────────────────────────────────
        ParkingService  parkingService  = new ParkingService(lot, new FirstAvailableSpotStrategy());
        PaymentService  paymentService  = new PaymentService(new HourlyPricingStrategy(50));

        // ── Create Vehicles via Factory ────────────────────────────
        Vehicle bike1  = VehicleFactory.create(VehicleType.BIKE,  "TN38AB1111");
        Vehicle car1   = VehicleFactory.create(VehicleType.CAR,   "TN38AB2222");
        Vehicle car2   = VehicleFactory.create(VehicleType.CAR,   "TN38AB3333");
        Vehicle truck1 = VehicleFactory.create(VehicleType.TRUCK, "TN38AB4444");
        Vehicle bike2  = VehicleFactory.create(VehicleType.BIKE,  "TN38AB5555");

        // ── Park Vehicles ──────────────────────────────────────────
        parkingService.parkVehicle(bike1);
        parkingService.parkVehicle(car1);
        parkingService.parkVehicle(car2);
        parkingService.parkVehicle(truck1);
        parkingService.parkVehicle(bike2);

        // ── Display Status ─────────────────────────────────────────
        parkingService.displayAvailableSpots();
        parkingService.displayParkingStatus();

        // ── Duplicate Park Attempt ─────────────────────────────────
        System.out.println("\n===== DUPLICATE PARK ATTEMPT =====");
        try {
            parkingService.parkVehicle(car1);
        } catch (IllegalStateException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // ── Unpark / Payment ───────────────────────────────────────
        parkingService.unparkVehicle("TN38AB2222", paymentService);
        parkingService.unparkVehicle("TN38AB4444", paymentService);

        // ── Status After Exit ──────────────────────────────────────
        parkingService.displayParkingStatus();

        // ── Parking Full Scenario ──────────────────────────────────
        // Fill remaining large spots
        Vehicle truck2 = VehicleFactory.create(VehicleType.TRUCK, "TN38AB6666");
        Vehicle truck3 = VehicleFactory.create(VehicleType.TRUCK, "TN38AB7777");
        Vehicle truck4 = VehicleFactory.create(VehicleType.TRUCK, "TN38AB8888");
        parkingService.parkVehicle(truck2);
        parkingService.parkVehicle(truck3);

        System.out.println("\n===== PARKING FULL SCENARIO =====");
        try {
            parkingService.parkVehicle(truck4);
        } catch (IllegalStateException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // ── Invalid Ticket Scenario ────────────────────────────────
        System.out.println("\n===== INVALID TICKET SCENARIO =====");
        try {
            parkingService.unparkVehicle("TN38AB9999", paymentService);
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
