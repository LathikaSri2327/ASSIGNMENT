package com.movieticket;

import com.movieticket.enums.PaymentMethod;
import com.movieticket.enums.SeatType;
import com.movieticket.exception.SeatUnavailableException;
import com.movieticket.model.*;
import com.movieticket.notification.EmailNotification;
import com.movieticket.repository.*;
import com.movieticket.service.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // ── Wire up dependencies ──────────────────────────────────────────────
        UserRepository userRepo = new UserRepository();
        MovieRepository movieRepo = new MovieRepository();
        TheatreRepository theatreRepo = new TheatreRepository();
        ShowRepository showRepo = new ShowRepository();
        BookingRepository bookingRepo = new BookingRepository();

        UserService userService = new UserService(userRepo);
        MovieService movieService = new MovieService(movieRepo);
        TheatreService theatreService = new TheatreService(theatreRepo);
        ShowService showService = new ShowService(showRepo);
        SeatService seatService = new SeatService();
        PaymentService paymentService = new PaymentService();
        BookingService bookingService = new BookingService(
                bookingRepo, seatService, paymentService, new EmailNotification());

        separator("1. REGISTER USERS");
        User alice = userService.registerUser("Alice", "alice@example.com", "9000000001");
        User bob = userService.registerUser("Bob", "bob@example.com", "9000000002");

        separator("2. ADD MOVIES");
        Movie inception = movieService.addMovie("Inception", "English", "Sci-Fi", 148);
        Movie rrrMovie = movieService.addMovie("RRR", "Telugu", "Action", 182);
        Movie dangal = movieService.addMovie("Dangal", "Hindi", "Drama", 161);

        separator("3. ADD THEATRES & SCREENS & SEATS");
        Theatre pvr = theatreService.addTheatre("PVR Cinemas", "Mumbai");
        Theatre inox = theatreService.addTheatre("INOX", "Delhi");

        Screen pvrScreen1 = theatreService.addScreen(pvr, 1);
        Screen pvrScreen2 = theatreService.addScreen(pvr, 2);
        Screen inoxScreen1 = theatreService.addScreen(inox, 1);

        // Add seats to PVR Screen 1
        Seat pA1 = new Seat("A1", SeatType.REGULAR);
        Seat pA2 = new Seat("A2", SeatType.REGULAR);
        Seat pB1 = new Seat("B1", SeatType.PREMIUM);
        Seat pB2 = new Seat("B2", SeatType.PREMIUM);
        Seat pC1 = new Seat("C1", SeatType.RECLINER);
        for (Seat s : List.of(pA1, pA2, pB1, pB2, pC1)) theatreService.addSeat(pvrScreen1, s);

        // Add seats to PVR Screen 2
        Seat p2A1 = new Seat("A1", SeatType.REGULAR);
        Seat p2A2 = new Seat("A2", SeatType.REGULAR);
        for (Seat s : List.of(p2A1, p2A2)) theatreService.addSeat(pvrScreen2, s);

        // Add seats to INOX Screen 1
        Seat iA1 = new Seat("A1", SeatType.REGULAR);
        Seat iA2 = new Seat("A2", SeatType.REGULAR);
        Seat iB1 = new Seat("B1", SeatType.PREMIUM);
        for (Seat s : List.of(iA1, iA2, iB1)) theatreService.addSeat(inoxScreen1, s);

        separator("4. CREATE SHOWS");
        LocalDateTime tomorrow10am = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0);
        LocalDateTime tomorrow2pm = LocalDateTime.now().plusDays(1).withHour(14).withMinute(0);
        LocalDateTime tomorrow6pm = LocalDateTime.now().plusDays(1).withHour(18).withMinute(0);

        Map<SeatType, BigDecimal> pvrPricing = Map.of(
                SeatType.REGULAR, new BigDecimal("200"),
                SeatType.PREMIUM, new BigDecimal("350"),
                SeatType.RECLINER, new BigDecimal("500")
        );
        Map<SeatType, BigDecimal> inoxPricing = Map.of(
                SeatType.REGULAR, new BigDecimal("180"),
                SeatType.PREMIUM, new BigDecimal("300")
        );

        Show show1 = showService.createShow(inception, pvrScreen1, pvr, tomorrow10am, pvrPricing);
        Show show2 = showService.createShow(rrrMovie, pvrScreen2, pvr, tomorrow2pm, pvrPricing);
        Show show3 = showService.createShow(dangal, inoxScreen1, inox, tomorrow6pm, inoxPricing);

        separator("5. SEARCH MOVIES");
        System.out.println("Search by title 'RRR': " + movieService.searchByTitle("RRR"));
        System.out.println("Search by language 'Hindi': " + movieService.searchByLanguage("Hindi"));
        System.out.println("Search by genre 'Action': " + movieService.searchByGenre("Action"));

        separator("6. DISPLAY AVAILABLE SHOWS");
        System.out.println("Shows in Mumbai:");
        showService.getShowsByCity("Mumbai").forEach(s -> System.out.println("  " + s));
        System.out.println("Shows for Inception:");
        showService.getShowsByMovie(inception).forEach(s -> System.out.println("  " + s));

        separator("7. DISPLAY AVAILABLE SEATS FOR SHOW 1");
        List<Seat> availableSeats = seatService.getAvailableSeats(show1);
        System.out.println("Available seats for [" + show1.getMovie().getTitle() + "]:");
        availableSeats.forEach(s -> System.out.println("  " + s + " | Price: ₹" + show1.getPriceForSeat(s)));

        separator("8. ALICE BOOKS A1 + B1 IN SHOW 1");
        List<Seat> aliceSeats = List.of(pA1, pB1);
        Booking aliceBooking = bookingService.createBooking(alice, show1, aliceSeats);
        bookingService.confirmBooking(aliceBooking.getBookingId(), PaymentMethod.UPI);

        separator("9. BOB ATTEMPTS TO BOOK THE SAME SEATS (A1 + B1) — SHOULD FAIL");
        try {
            Booking bobBooking = bookingService.createBooking(bob, show1, List.of(pA1, pB1));
            bookingService.confirmBooking(bobBooking.getBookingId(), PaymentMethod.CARD);
        } catch (SeatUnavailableException e) {
            System.out.println("  DUPLICATE BOOKING REJECTED: " + e.getMessage());
        }

        separator("10. BOB BOOKS DIFFERENT SEATS (A2 + C1) — SHOULD SUCCEED");
        List<Seat> bobSeats = List.of(pA2, pC1);
        Booking bobBooking = bookingService.createBooking(bob, show1, bobSeats);
        bookingService.confirmBooking(bobBooking.getBookingId(), PaymentMethod.CARD);

        separator("11. TEST PAYMENT FAILURE AND SEAT RELEASE");
        Show show2Fresh = show2; // use show2 which has fresh seats
        List<Seat> failSeats = List.of(p2A1);
        Booking failBooking = bookingService.createBooking(alice, show2Fresh, failSeats);
        System.out.println("  Available before failed payment: " + seatService.getAvailableSeats(show2Fresh).size());
        bookingService.confirmBooking(failBooking.getBookingId(), PaymentMethod.CARD, true); // simulate failure
        System.out.println("  Available after failed payment (seats released): " +
                seatService.getAvailableSeats(show2Fresh).size());

        separator("12. TEST BOOKING CANCELLATION");
        System.out.println("  Cancelling Alice's booking: " + aliceBooking.getBookingId());
        bookingService.cancelBooking(aliceBooking.getBookingId(), PaymentMethod.UPI);
        System.out.println("  Available seats after cancellation: " +
                seatService.getAvailableSeats(show1).size());

        separator("13. TEST SEAT LOCK EXPIRATION");
        List<Seat> lockTestSeats = List.of(iA1, iA2);
        Booking lockTestBooking = bookingService.createBooking(bob, show3, lockTestSeats);
        System.out.println("  Seats available before expiry: " + seatService.getAvailableSeats(show3).size());
        seatService.simulateLockExpiry(show3, lockTestSeats);
        List<Seat> afterExpiry = seatService.getAvailableSeats(show3);
        System.out.println("  Seats available after lock expiry: " + afterExpiry.size() +
                " (expired locks released)");

        separator("14. BOOKING HISTORY");
        System.out.println("Alice's booking history:");
        bookingService.getBookingHistory(alice.getUserId())
                .forEach(b -> System.out.println("  " + b));
        System.out.println("Bob's booking history:");
        bookingService.getBookingHistory(bob.getUserId())
                .forEach(b -> System.out.println("  " + b));

        separator("ALL TESTS COMPLETED");
    }

    private static void separator(String title) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  " + title);
        System.out.println("=".repeat(60));
    }
}
