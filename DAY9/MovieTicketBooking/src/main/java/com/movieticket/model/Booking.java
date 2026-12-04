package com.movieticket.model;

import com.movieticket.enums.BookingStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Booking {
    private final String bookingId;
    private final User user;
    private final Show show;
    private final List<Seat> seats;
    private final BigDecimal totalAmount;
    private final LocalDateTime createdAt;
    private BookingStatus status;

    public Booking(User user, Show show, List<Seat> seats, BigDecimal totalAmount) {
        this.bookingId = UUID.randomUUID().toString();
        this.user = user;
        this.show = show;
        this.seats = List.copyOf(seats);
        this.totalAmount = totalAmount;
        this.createdAt = LocalDateTime.now();
        this.status = BookingStatus.PENDING;
    }

    public String getBookingId() { return bookingId; }
    public User getUser() { return user; }
    public Show getShow() { return show; }
    public List<Seat> getSeats() { return seats; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Booking{id='" + bookingId + "', user='" + user.getName() +
               "', movie='" + show.getMovie().getTitle() + "', seats=" + seats.size() +
               ", amount=" + totalAmount + ", status=" + status + "}";
    }
}
