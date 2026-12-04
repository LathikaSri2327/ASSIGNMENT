package com.movieticket.notification;

import com.movieticket.model.Booking;

public interface NotificationService {
    void notifyBookingConfirmed(Booking booking);
    void notifyBookingCancelled(Booking booking);
    void notifyPaymentFailed(Booking booking);
}
