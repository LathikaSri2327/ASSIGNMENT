package com.movieticket.model;

import com.movieticket.enums.SeatType;
import java.util.UUID;

public class Seat {
    private final String seatId;
    private final String seatNumber;
    private final SeatType seatType;

    public Seat(String seatNumber, SeatType seatType) {
        this.seatId = UUID.randomUUID().toString();
        this.seatNumber = seatNumber;
        this.seatType = seatType;
    }

    public String getSeatId() { return seatId; }
    public String getSeatNumber() { return seatNumber; }
    public SeatType getSeatType() { return seatType; }

    @Override
    public String toString() {
        return "Seat{number='" + seatNumber + "', type=" + seatType + "}";
    }
}
