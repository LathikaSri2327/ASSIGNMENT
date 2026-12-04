package com.movieticket.strategy;

import java.math.BigDecimal;

public class CashPayment implements PaymentStrategy {
    @Override
    public boolean pay(String bookingId, BigDecimal amount) {
        System.out.println("  [CASH] Processing payment of ₹" + amount + " for booking " + bookingId);
        return true;
    }

    @Override
    public boolean refund(String bookingId, BigDecimal amount) {
        System.out.println("  [CASH] Refunding ₹" + amount + " for booking " + bookingId);
        return true;
    }
}
