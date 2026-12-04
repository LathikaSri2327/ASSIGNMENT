package com.movieticket.service;

import com.movieticket.enums.SeatStatus;
import com.movieticket.exception.SeatUnavailableException;
import com.movieticket.model.Seat;
import com.movieticket.model.Show;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class SeatService {

    private static final int LOCK_DURATION_MINUTES = 10;

    /**
     * Returns seats that are AVAILABLE for the given show.
     * Also expires stale locks before checking.
     */
    public List<Seat> getAvailableSeats(Show show) {
        expireStaleLocksForShow(show);
        Map<String, SeatStatus> statusMap = show.getSeatStatusMap();
        return show.getScreen().getSeats().stream()
                .filter(seat -> statusMap.get(seat.getSeatId()) == SeatStatus.AVAILABLE)
                .toList();
    }

    /**
     * Atomically locks the requested seats for a booking.
     * Synchronized on the show object to prevent double-booking.
     */
    public synchronized void lockSeats(Show show, List<Seat> seats, String bookingId) {
        expireStaleLocksForShow(show);

        // Validate all seats are available before locking any
        for (Seat seat : seats) {
            SeatStatus status = show.getSeatStatusMap().get(seat.getSeatId());
            if (status != SeatStatus.AVAILABLE) {
                throw new SeatUnavailableException(
                        "Seat " + seat.getSeatNumber() + " is not available (status: " + status + ")");
            }
        }

        // Lock all seats atomically
        LocalDateTime expiry = LocalDateTime.now().plusMinutes(LOCK_DURATION_MINUTES);
        for (Seat seat : seats) {
            show.getSeatStatusMap().put(seat.getSeatId(), SeatStatus.LOCKED);
            show.getSeatLockOwner().put(seat.getSeatId(), bookingId);
            show.getSeatLockExpiry().put(seat.getSeatId(), expiry);
        }
        System.out.println("  Locked " + seats.size() + " seat(s) for booking " + bookingId +
                " until " + expiry);
    }

    /**
     * Marks seats as BOOKED after successful payment.
     * Validates that the booking still owns the lock.
     */
    public synchronized void confirmSeats(Show show, List<Seat> seats, String bookingId) {
        for (Seat seat : seats) {
            String owner = show.getSeatLockOwner().get(seat.getSeatId());
            if (!bookingId.equals(owner)) {
                throw new SeatUnavailableException(
                        "Seat " + seat.getSeatNumber() + " lock expired or owned by another booking.");
            }
            show.getSeatStatusMap().put(seat.getSeatId(), SeatStatus.BOOKED);
            show.getSeatLockOwner().remove(seat.getSeatId());
            show.getSeatLockExpiry().remove(seat.getSeatId());
        }
    }

    /**
     * Releases locked or booked seats back to AVAILABLE.
     */
    public synchronized void releaseSeats(Show show, List<Seat> seats, String bookingId) {
        for (Seat seat : seats) {
            String owner = show.getSeatLockOwner().get(seat.getSeatId());
            SeatStatus status = show.getSeatStatusMap().get(seat.getSeatId());
            // Only release if this booking owns the lock, or seat is BOOKED (cancellation)
            if (bookingId.equals(owner) || status == SeatStatus.BOOKED) {
                show.getSeatStatusMap().put(seat.getSeatId(), SeatStatus.AVAILABLE);
                show.getSeatLockOwner().remove(seat.getSeatId());
                show.getSeatLockExpiry().remove(seat.getSeatId());
            }
        }
        System.out.println("  Released " + seats.size() + " seat(s) back to AVAILABLE.");
    }

    private void expireStaleLocksForShow(Show show) {
        LocalDateTime now = LocalDateTime.now();
        show.getSeatLockExpiry().forEach((seatId, expiry) -> {
            if (now.isAfter(expiry) && show.getSeatStatusMap().get(seatId) == SeatStatus.LOCKED) {
                show.getSeatStatusMap().put(seatId, SeatStatus.AVAILABLE);
                show.getSeatLockOwner().remove(seatId);
                System.out.println("  [LOCK EXPIRED] Seat lock expired for seatId: " + seatId);
            }
        });
        show.getSeatLockExpiry().entrySet().removeIf(e -> now.isAfter(e.getValue()));
    }

    /**
     * Simulates lock expiration by backdating the lock expiry for testing.
     */
    public synchronized void simulateLockExpiry(Show show, List<Seat> seats) {
        LocalDateTime past = LocalDateTime.now().minusMinutes(LOCK_DURATION_MINUTES + 1);
        for (Seat seat : seats) {
            if (show.getSeatStatusMap().get(seat.getSeatId()) == SeatStatus.LOCKED) {
                show.getSeatLockExpiry().put(seat.getSeatId(), past);
            }
        }
        System.out.println("  [TEST] Simulated lock expiry for " + seats.size() + " seat(s).");
    }
}
