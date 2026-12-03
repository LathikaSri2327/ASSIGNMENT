package model;

import java.time.LocalDateTime;
import java.util.UUID;

public class ParkingTicket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final int floorNumber;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private boolean active;

    public ParkingTicket(Vehicle vehicle, ParkingSpot spot, int floorNumber) {
        this.ticketId    = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.vehicle     = vehicle;
        this.spot        = spot;
        this.floorNumber = floorNumber;
        this.entryTime   = LocalDateTime.now();
        this.active      = true;
    }

    public void closeTicket() {
        this.exitTime = LocalDateTime.now();
        this.active   = false;
    }

    public String getTicketId()       { return ticketId; }
    public Vehicle getVehicle()       { return vehicle; }
    public ParkingSpot getSpot()      { return spot; }
    public int getFloorNumber()       { return floorNumber; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime()  { return exitTime; }
    public boolean isActive()         { return active; }
}
