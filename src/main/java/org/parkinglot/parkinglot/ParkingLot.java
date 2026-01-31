package org.parkinglot.parkinglot;

import lombok.Getter;
import lombok.Setter;
import org.parkinglot.Entity.Vehicle;
import org.parkinglot.payment.Payment;
import org.parkinglot.ticket.Ticket;

@Getter
@Setter
public class ParkingLot {

    public ParkingBuilding parkingBuilding;

    public EntranceGate entranceGate;

    public ExitGate exitGate;


    public ParkingLot(ParkingBuilding parkingBuilding, EntranceGate entranceGate,ExitGate exitGate) {
        this.parkingBuilding = parkingBuilding;
        this.entranceGate = entranceGate;
        this.exitGate = exitGate;
    }

    public Ticket vehicleArrives(ParkingBuilding parkingBuilding , Vehicle vehicle){

        return entranceGate.enter(parkingBuilding,vehicle);
    }

    public void vehicleLeaves(Ticket ticket, Payment payment, ParkingBuilding parkingBuilding){
            exitGate.vehicleExits(ticket,payment,parkingBuilding);
    }



}
