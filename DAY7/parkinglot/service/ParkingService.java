package service;

import model.ParkingSpot;
import model.ParkingTicket;
import model.Vehicle;
import strategy.ParkingStrategy;

public class ParkingService {

    private final ParkingLot parkingLot;
    private final ParkingStrategy parkingStrategy;

    public ParkingService(ParkingLot parkingLot, ParkingStrategy parkingStrategy) {
        this.parkingLot      = parkingLot;
        this.parkingStrategy = parkingStrategy;
    }

    public ParkingTicket parkVehicle(Vehicle vehicle) {
        if (parkingLot.hasActiveTicket(vehicle.getLicensePlate())) {
            throw new IllegalStateException("Vehicle " + vehicle.getLicensePlate() + " is already parked.");
        }

        ParkingSpot spot = parkingLot.findAvailableSpot(vehicle, parkingStrategy)
                .orElseThrow(() -> new IllegalStateException("Parking full! No available spot for " + vehicle.getVehicleType()));

        ParkingTicket ticket = parkingLot.generateTicket(vehicle, spot);

        System.out.println("\n===== PARKING LOT SYSTEM =====");
        System.out.println("Vehicle      : " + vehicle.getLicensePlate());
        System.out.println("Vehicle Type : " + vehicle.getVehicleType());
        System.out.println("Parking Floor: " + ticket.getFloorNumber());
        System.out.println("Parking Spot : " + spot.getSpotId());
        System.out.println("Ticket ID    : " + ticket.getTicketId());
        System.out.println("Status       : PARKED");
        System.out.println("Ticket Generated Successfully!");

        return ticket;
    }

    public void unparkVehicle(String licensePlate, PaymentService paymentService) {
        ParkingTicket ticket = parkingLot.getActiveTicket(licensePlate);
        if (ticket == null) {
            throw new IllegalArgumentException("No active ticket found for vehicle: " + licensePlate);
        }

        // Close ticket to record exit time
        parkingLot.closeTicket(licensePlate);

        double fee = paymentService.calculateFee(ticket);
        boolean paid = paymentService.processPayment(ticket, fee);

        System.out.println("\n===== EXIT DETAILS =====");
        System.out.println("Vehicle          : " + licensePlate);
        System.out.println("Parking Floor    : " + ticket.getFloorNumber());
        System.out.println("Parking Spot     : " + ticket.getSpot().getSpotId());
        System.out.println("Parking Fee      : Rs." + (long) fee);
        System.out.println("Payment Status   : " + (paid ? "SUCCESS" : "FAILED"));

        if (paid) {
            ticket.getSpot().release();
            System.out.println("Parking Spot Released Successfully!");
        } else {
            // Re-open ticket if payment failed
            throw new IllegalStateException("Payment failed for vehicle: " + licensePlate);
        }
    }

    public void displayAvailableSpots() {
        System.out.println("\n===== AVAILABLE SPOTS =====");
        for (var floor : parkingLot.getFloors()) {
            System.out.println("Floor " + floor.getFloorNumber() + ":");
            floor.getSpots().stream()
                 .filter(s -> s.isAvailable())
                 .forEach(s -> System.out.println("  " + s.getSpotId() + " [" + s.getSpotType() + "]"));
        }
    }

    public void displayParkingStatus() {
        System.out.println("\n===== PARKING STATUS =====");
        for (var floor : parkingLot.getFloors()) {
            floor.displayStatus();
        }
    }
}
