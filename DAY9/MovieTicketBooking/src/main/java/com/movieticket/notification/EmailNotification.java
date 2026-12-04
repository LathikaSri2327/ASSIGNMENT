package com.movieticket.notification;

import com.movieticket.model.Booking;

public class EmailNotification implements NotificationService {
    @Override
    public void notifyBookingConfirmed(Booking booking) {
        System.out.println("  [EMAIL] Booking confirmed! ID: " + booking.getBookingId() +
                " sent to " + booking.getUser().getEmail());
    }

    @Override
    public void notifyBookingCancelled(Booking booking) {
        System.out.println("  [EMAIL] Booking cancelled. ID: " + booking.getBookingId() +
                " sent to " + booking.getUser().getEmail());
    }

    @Override
    public void notifyPaymentFailed(Booking booking) {
        System.out.println("  [EMAIL] Payment failed for booking ID: " + booking.getBookingId() +
                " sent to " + booking.getUser().getEmail());
    }
}
