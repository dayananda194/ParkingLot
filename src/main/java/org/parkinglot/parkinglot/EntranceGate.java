package org.parkinglot.parkinglot;

import org.parkinglot.Entity.Vehicle;
import org.parkinglot.ticket.Ticket;

public class EntranceGate {

    public Ticket enter(ParkingBuilding parkingBuilding , Vehicle vehicle){
        return parkingBuilding.allocate(vehicle);
    }
}
