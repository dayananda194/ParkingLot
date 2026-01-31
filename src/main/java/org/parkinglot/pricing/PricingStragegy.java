package org.parkinglot.pricing;
import org.parkinglot.ticket.Ticket;

public interface PricingStragegy {

    public double calculatePrice(Ticket ticket);

}
