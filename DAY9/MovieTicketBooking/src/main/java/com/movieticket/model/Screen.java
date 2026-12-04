package com.movieticket.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Screen {
    private final String screenId;
    private final int screenNumber;
    private final List<Seat> seats;

    public Screen(int screenNumber) {
        this.screenId = UUID.randomUUID().toString();
        this.screenNumber = screenNumber;
        this.seats = new ArrayList<>();
    }

    public void addSeat(Seat seat) { seats.add(seat); }

    public String getScreenId() { return screenId; }
    public int getScreenNumber() { return screenNumber; }
    public List<Seat> getSeats() { return Collections.unmodifiableList(seats); }

    @Override
    public String toString() {
        return "Screen{number=" + screenNumber + ", seats=" + seats.size() + "}";
    }
}
