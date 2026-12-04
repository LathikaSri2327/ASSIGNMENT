package com.movieticket.model;

import com.movieticket.enums.SeatStatus;
import com.movieticket.enums.SeatType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Show {
    private final String showId;
    private final Movie movie;
    private final Screen screen;
    private final Theatre theatre;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final Map<SeatType, BigDecimal> pricing;

    // Per-show seat status: seatId -> SeatStatus
    private final Map<String, SeatStatus> seatStatusMap;
    // seatId -> bookingId that locked it
    private final Map<String, String> seatLockOwner;
    // seatId -> lock expiry time
    private final Map<String, LocalDateTime> seatLockExpiry;

    public Show(Movie movie, Screen screen, Theatre theatre, LocalDateTime startTime, Map<SeatType, BigDecimal> pricing) {
        this.showId = UUID.randomUUID().toString();
        this.movie = movie;
        this.screen = screen;
        this.theatre = theatre;
        this.startTime = startTime;
        this.endTime = startTime.plusMinutes(movie.getDurationMinutes());
        this.pricing = new HashMap<>(pricing);
        this.seatStatusMap = new HashMap<>();
        this.seatLockOwner = new HashMap<>();
        this.seatLockExpiry = new HashMap<>();

        // Initialize all seats as AVAILABLE
        for (Seat seat : screen.getSeats()) {
            seatStatusMap.put(seat.getSeatId(), SeatStatus.AVAILABLE);
        }
    }

    public String getShowId() { return showId; }
    public Movie getMovie() { return movie; }
    public Screen getScreen() { return screen; }
    public Theatre getTheatre() { return theatre; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public Map<SeatType, BigDecimal> getPricing() { return pricing; }
    public Map<String, SeatStatus> getSeatStatusMap() { return seatStatusMap; }
    public Map<String, String> getSeatLockOwner() { return seatLockOwner; }
    public Map<String, LocalDateTime> getSeatLockExpiry() { return seatLockExpiry; }

    public BigDecimal getPriceForSeat(Seat seat) {
        return pricing.getOrDefault(seat.getSeatType(), BigDecimal.ZERO);
    }

    @Override
    public String toString() {
        return "Show{movie='" + movie.getTitle() + "', theatre='" + theatre.getName() +
               "', screen=" + screen.getScreenNumber() + ", time=" + startTime + "}";
    }
}
