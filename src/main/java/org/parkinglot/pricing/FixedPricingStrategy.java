package org.parkinglot.pricing;

import org.parkinglot.enums.VehicleType;
import org.parkinglot.ticket.Ticket;

public class FixedPricingStrategy implements  PricingStragegy {


    @Override
    public double calculatePrice(Ticket ticket) {

            if(ticket.getVehicle().getVehicleType().equals(VehicleType.FOUR_WHEELER))
                    return 400;
            return 200;
    }
}
