package org.parkinglot.ticket;

import lombok.Getter;
import lombok.Setter;
import org.parkinglot.Entity.Vehicle;
import org.parkinglot.enums.VehicleType;
import org.parkinglot.parkinglot.ParkingLevel;
import org.parkinglot.parkinglot.ParkingSpot;

import java.time.LocalDateTime;

@Getter
@Setter
public class Ticket {

    ParkingLevel level;
    ParkingSpot parkingSpot;
    Vehicle vehicle;
    LocalDateTime entryTime;

    public Ticket(ParkingLevel level, ParkingSpot parkingSpot, Vehicle vehicle,LocalDateTime entryTime) {
        this.level = level;
        this.parkingSpot = parkingSpot;
        this.vehicle = vehicle;
        this.entryTime = entryTime;
    }


}
