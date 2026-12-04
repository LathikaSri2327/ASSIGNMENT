package com.movieticket.model;

import com.movieticket.enums.PaymentMethod;
import com.movieticket.enums.PaymentStatus;

import java.math.BigDecimal;
import java.util.UUID;

public class Payment {
    private final String paymentId;
    private final String bookingId;
    private final BigDecimal amount;
    private final PaymentMethod paymentMethod;
    private PaymentStatus status;

    public Payment(String bookingId, BigDecimal amount, PaymentMethod paymentMethod) {
        this.paymentId = UUID.randomUUID().toString();
        this.bookingId = bookingId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = PaymentStatus.PENDING;
    }

    public String getPaymentId() { return paymentId; }
    public String getBookingId() { return bookingId; }
    public BigDecimal getAmount() { return amount; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Payment{id='" + paymentId + "', method=" + paymentMethod + ", amount=" + amount + ", status=" + status + "}";
    }
}
