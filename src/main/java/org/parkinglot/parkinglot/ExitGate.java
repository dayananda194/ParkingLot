package org.parkinglot.parkinglot;

import org.parkinglot.payment.Payment;
import org.parkinglot.pricing.CostComputation;
import org.parkinglot.ticket.Ticket;

public class ExitGate {

    CostComputation computation ;
    Payment payment ;

    public ExitGate(CostComputation computation) {
        this.computation = computation;
        this.payment  = payment;
    }
    public void vehicleExits(Ticket ticket, Payment payment,ParkingBuilding parkingBuilding){

        double amount = computation.findCostComputation(ticket);
        payment.pay(amount);
        parkingBuilding.release(ticket);
        System.out.println("Vehicle "+ticket.getVehicle().getVehicleNumber() + "unparked successfully at parking spot "+ticket.getParkingSpot().spotId);
    }
}
