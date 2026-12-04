package com.movieticket.repository;

import com.movieticket.model.Booking;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class BookingRepository {
    private final Map<String, Booking> store = new HashMap<>();

    public void save(Booking booking) { store.put(booking.getBookingId(), booking); }

    public Optional<Booking> findById(String bookingId) { return Optional.ofNullable(store.get(bookingId)); }

    public List<Booking> findByUserId(String userId) {
        return store.values().stream()
                .filter(b -> b.getUser().getUserId().equals(userId))
                .toList();
    }
}
