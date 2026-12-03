package model;

import enums.PaymentStatus;

public class Payment {
    private final String ticketId;
    private final double amount;
    private PaymentStatus status;

    public Payment(String ticketId, double amount) {
        this.ticketId = ticketId;
        this.amount   = amount;
        this.status   = PaymentStatus.PENDING;
    }

    public void markSuccess() { this.status = PaymentStatus.SUCCESS; }
    public void markFailed()  { this.status = PaymentStatus.FAILED; }

    public String getTicketId()      { return ticketId; }
    public double getAmount()        { return amount; }
    public PaymentStatus getStatus() { return status; }
}
