package com.movieticket.service;

import com.movieticket.enums.BookingStatus;
import com.movieticket.enums.PaymentMethod;
import com.movieticket.enums.PaymentStatus;
import com.movieticket.exception.BookingNotFoundException;
import com.movieticket.model.Booking;
import com.movieticket.model.Payment;
import com.movieticket.model.Seat;
import com.movieticket.model.Show;
import com.movieticket.model.User;
import com.movieticket.notification.NotificationService;
import com.movieticket.repository.BookingRepository;

import java.math.BigDecimal;
import java.util.List;

public class BookingService {
    private final BookingRepository bookingRepository;
    private final SeatService seatService;
    private final PaymentService paymentService;
    private final NotificationService notificationService;

    public BookingService(BookingRepository bookingRepository, SeatService seatService,
                          PaymentService paymentService, NotificationService notificationService) {
        this.bookingRepository = bookingRepository;
        this.seatService = seatService;
        this.paymentService = paymentService;
        this.notificationService = notificationService;
    }

    /**
     * Step 1: Create booking and lock seats atomically.
     */
    public Booking createBooking(User user, Show show, List<Seat> seats) {
        BigDecimal total = seats.stream()
                .map(show::getPriceForSeat)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Booking booking = new Booking(user, show, seats, total);
        bookingRepository.save(booking);

        // Lock seats — throws SeatUnavailableException if any seat is taken
        seatService.lockSeats(show, seats, booking.getBookingId());
        System.out.println("  Booking created (PENDING): " + booking.getBookingId() +
                " | Total: ₹" + total);
        return booking;
    }

    /**
     * Step 2: Process payment and confirm or fail the booking.
     */
    public Booking confirmBooking(String bookingId, PaymentMethod paymentMethod) {
        return confirmBooking(bookingId, paymentMethod, false);
    }

    public Booking confirmBooking(String bookingId, PaymentMethod paymentMethod, boolean simulateFailure) {
        Booking booking = getBookingOrThrow(bookingId);

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new IllegalStateException("Booking is not in PENDING state: " + booking.getStatus());
        }

        Payment payment = paymentService.processPayment(
                bookingId, booking.getTotalAmount(), paymentMethod, simulateFailure);

        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            seatService.confirmSeats(booking.getShow(), booking.getSeats(), bookingId);
            booking.setStatus(BookingStatus.CONFIRMED);
            bookingRepository.save(booking);
            notificationService.notifyBookingConfirmed(booking);
            System.out.println("  Booking CONFIRMED: " + booking.getBookingId());
        } else {
            seatService.releaseSeats(booking.getShow(), booking.getSeats(), bookingId);
            booking.setStatus(BookingStatus.PAYMENT_FAILED);
            bookingRepository.save(booking);
            notificationService.notifyPaymentFailed(booking);
            System.out.println("  Booking PAYMENT_FAILED: " + booking.getBookingId());
        }
        return booking;
    }

    /**
     * Cancel a confirmed booking and refund.
     */
    public Booking cancelBooking(String bookingId, PaymentMethod originalPaymentMethod) {
        Booking booking = getBookingOrThrow(bookingId);

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new IllegalStateException("Only CONFIRMED bookings can be cancelled.");
        }

        seatService.releaseSeats(booking.getShow(), booking.getSeats(), bookingId);
        paymentService.refundPayment(bookingId, booking.getTotalAmount(), originalPaymentMethod);
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
        notificationService.notifyBookingCancelled(booking);
        System.out.println("  Booking CANCELLED: " + booking.getBookingId());
        return booking;
    }

    public List<Booking> getBookingHistory(String userId) {
        return bookingRepository.findByUserId(userId);
    }

    private Booking getBookingOrThrow(String bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found: " + bookingId));
    }
}
