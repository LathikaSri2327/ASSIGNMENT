package service;

import model.ParkingFloor;
import model.ParkingSpot;
import model.ParkingTicket;
import model.Vehicle;
import strategy.ParkingStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ParkingLot {

    private static ParkingLot instance;

    private final String name;
    private final List<ParkingFloor> floors;
    // licensePlate -> active ticket
    private final Map<String, ParkingTicket> activeTickets;
    // spotId -> floorNumber (for quick floor lookup)
    private final Map<String, Integer> spotFloorMap;

    private ParkingLot(String name) {
        this.name          = name;
        this.floors        = new ArrayList<>();
        this.activeTickets = new HashMap<>();
        this.spotFloorMap  = new HashMap<>();
    }

    public static ParkingLot getInstance(String name) {
        if (instance == null) {
            instance = new ParkingLot(name);
        }
        return instance;
    }

    /** For testing – resets the singleton */
    public static void reset() { instance = null; }

    public void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    public void addSpot(int floorNumber, ParkingSpot spot) {
        floors.stream()
              .filter(f -> f.getFloorNumber() == floorNumber)
              .findFirst()
              .orElseThrow(() -> new IllegalArgumentException("Floor " + floorNumber + " not found"))
              .addSpot(spot);
        spotFloorMap.put(spot.getSpotId(), floorNumber);
    }

    public Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle, ParkingStrategy strategy) {
        return strategy.findSpot(floors, vehicle);
    }

    public ParkingTicket generateTicket(Vehicle vehicle, ParkingSpot spot) {
        int floorNumber = spotFloorMap.get(spot.getSpotId());
        spot.park(vehicle);
        ParkingTicket ticket = new ParkingTicket(vehicle, spot, floorNumber);
        activeTickets.put(vehicle.getLicensePlate(), ticket);
        return ticket;
    }

    public ParkingTicket getActiveTicket(String licensePlate) {
        return activeTickets.get(licensePlate);
    }

    public void closeTicket(String licensePlate) {
        ParkingTicket ticket = activeTickets.remove(licensePlate);
        if (ticket != null) ticket.closeTicket();
    }

    public boolean hasActiveTicket(String licensePlate) {
        return activeTickets.containsKey(licensePlate);
    }

    public List<ParkingFloor> getFloors() { return floors; }
    public String getName()               { return name; }
}
