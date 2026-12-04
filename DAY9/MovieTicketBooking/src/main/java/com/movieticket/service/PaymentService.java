package com.movieticket.service;

import com.movieticket.enums.PaymentMethod;
import com.movieticket.enums.PaymentStatus;
import com.movieticket.model.Payment;
import com.movieticket.strategy.PaymentStrategy;
import com.movieticket.factory.PaymentFactory;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class PaymentService {
    private final Map<String, Payment> paymentStore = new HashMap<>();

    public Payment processPayment(String bookingId, BigDecimal amount, PaymentMethod method) {
        Payment payment = new Payment(bookingId, amount, method);
        PaymentStrategy strategy = PaymentFactory.getStrategy(method);
        boolean success = strategy.pay(bookingId, amount);
        payment.setStatus(success ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
        paymentStore.put(payment.getPaymentId(), payment);
        return payment;
    }

    public Payment processPayment(String bookingId, BigDecimal amount, PaymentMethod method, boolean simulateFailure) {
        Payment payment = new Payment(bookingId, amount, method);
        if (simulateFailure) {
            System.out.println("  [" + method + "] Simulating payment failure for booking " + bookingId);
            payment.setStatus(PaymentStatus.FAILED);
        } else {
            PaymentStrategy strategy = PaymentFactory.getStrategy(method);
            boolean success = strategy.pay(bookingId, amount);
            payment.setStatus(success ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
        }
        paymentStore.put(payment.getPaymentId(), payment);
        return payment;
    }

    public boolean refundPayment(String bookingId, BigDecimal amount, PaymentMethod method) {
        PaymentStrategy strategy = PaymentFactory.getStrategy(method);
        return strategy.refund(bookingId, amount);
    }

    public Optional<Payment> findByPaymentId(String paymentId) {
        return Optional.ofNullable(paymentStore.get(paymentId));
    }
}
