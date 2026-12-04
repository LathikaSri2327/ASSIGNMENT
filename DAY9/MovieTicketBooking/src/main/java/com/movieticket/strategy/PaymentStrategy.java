package com.movieticket.strategy;

import java.math.BigDecimal;

public interface PaymentStrategy {
    boolean pay(String bookingId, BigDecimal amount);
    boolean refund(String bookingId, BigDecimal amount);
}
