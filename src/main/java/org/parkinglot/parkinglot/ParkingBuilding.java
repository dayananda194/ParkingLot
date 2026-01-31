package org.parkinglot.parkinglot;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.parkinglot.Entity.Vehicle;
import org.parkinglot.enums.VehicleType;
import org.parkinglot.spotmanagers.ParkingSpotManager;
import org.parkinglot.ticket.Ticket;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class ParkingBuilding {

    List<ParkingLevel> levels;


    public Ticket allocate(Vehicle vehicle){

        for(ParkingLevel level : levels){

            if(level.hasAvailableSpot(vehicle.getVehicleType())){
                ParkingSpot  parkingSpot =  level.park(vehicle.getVehicleType());
                Ticket ticket = new Ticket(level,parkingSpot,vehicle, LocalDateTime.now());
                System.out.println("Vehicle "+vehicle.getVehicleNumber()+" parked to "+parkingSpot.spotId+" in level "+level.level + " at time "+ticket.getEntryTime());
                return ticket;
            }
        }
        throw new RuntimeException("No available spot found for vehicle type "+vehicle.getVehicleType());
    }

    public void release(Ticket ticket){

        ticket.getLevel().getManagers().get(ticket.getVehicle().getVehicleType()).unpark(ticket.getParkingSpot());
    }

}
