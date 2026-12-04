package com.movieticket.strategy;

import java.math.BigDecimal;

public class CardPayment implements PaymentStrategy {
    @Override
    public boolean pay(String bookingId, BigDecimal amount) {
        System.out.println("  [CARD] Processing payment of ₹" + amount + " for booking " + bookingId);
        return true;
    }

    @Override
    public boolean refund(String bookingId, BigDecimal amount) {
        System.out.println("  [CARD] Refunding ₹" + amount + " for booking " + bookingId);
        return true;
    }
}
