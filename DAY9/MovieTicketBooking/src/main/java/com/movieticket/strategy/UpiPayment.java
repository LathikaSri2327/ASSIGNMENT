package com.movieticket.strategy;

import java.math.BigDecimal;

public class UpiPayment implements PaymentStrategy {
    @Override
    public boolean pay(String bookingId, BigDecimal amount) {
        System.out.println("  [UPI] Processing payment of ₹" + amount + " for booking " + bookingId);
        return true; // Simulated success
    }

    @Override
    public boolean refund(String bookingId, BigDecimal amount) {
        System.out.println("  [UPI] Refunding ₹" + amount + " for booking " + bookingId);
        return true;
    }
}
