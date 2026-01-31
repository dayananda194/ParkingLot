package org.parkinglot.pricing;

import org.parkinglot.enums.VehicleType;
import org.parkinglot.ticket.Ticket;

import java.time.LocalDateTime;

public class HourlyPricingStrategy implements  PricingStragegy{


    @Override
    public double calculatePrice(Ticket ticket) {
        if(ticket.getVehicle().getVehicleType().equals(VehicleType.FOUR_WHEELER))
                return (LocalDateTime.now().getHour()-ticket.getEntryTime().getHour())*400;
        else
                return (LocalDateTime.now().getHour()-ticket.getEntryTime().getHour())*200;
    }


}
