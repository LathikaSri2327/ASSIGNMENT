package service;

import model.Payment;
import model.ParkingTicket;
import strategy.PricingStrategy;

public class PaymentService {

    private final PricingStrategy pricingStrategy;

    public PaymentService(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public double calculateFee(ParkingTicket ticket) {
        return pricingStrategy.calculateFee(ticket);
    }

    public boolean processPayment(ParkingTicket ticket, double amount) {
        Payment payment = new Payment(ticket.getTicketId(), amount);
        // Simulate successful payment (extend here for real gateway integration)
        payment.markSuccess();
        return payment.getStatus().name().equals("SUCCESS");
    }
}
