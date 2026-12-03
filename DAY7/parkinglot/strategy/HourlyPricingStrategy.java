package strategy;

import model.ParkingTicket;
import java.time.Duration;

public class HourlyPricingStrategy implements PricingStrategy {
    private final double ratePerHour;

    public HourlyPricingStrategy(double ratePerHour) {
        this.ratePerHour = ratePerHour;
    }

    @Override
    public double calculateFee(ParkingTicket ticket) {
        if (ticket.getExitTime() == null) {
            throw new IllegalStateException("Ticket has not been closed yet.");
        }
        long minutes = Duration.between(ticket.getEntryTime(), ticket.getExitTime()).toMinutes();
        long hours   = Math.max(1, (long) Math.ceil(minutes / 60.0)); // minimum 1 hour
        return hours * ratePerHour;
    }
}
