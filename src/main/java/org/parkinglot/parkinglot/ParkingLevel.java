package org.parkinglot.parkinglot;

import lombok.Getter;
import lombok.Setter;
import org.parkinglot.enums.VehicleType;
import org.parkinglot.spotmanagers.ParkingSpotManager;

import java.util.Map;

@Getter
@Setter
public class ParkingLevel {

    int level;
    Map<VehicleType, ParkingSpotManager>  managers;

    public ParkingLevel(int level,Map<VehicleType, ParkingSpotManager> managers) {
        this.level = level;
        this.managers = managers;
    }

    public boolean hasAvailableSpot(VehicleType vehicleType) {
        ParkingSpotManager parkingSpotManager =  managers.get(vehicleType);
        return parkingSpotManager!=null && parkingSpotManager.hasFreeSpot();
    }

    public ParkingSpot park(VehicleType vehicleType) {
        ParkingSpotManager parkingSpotManager =  managers.get(vehicleType);
        if(parkingSpotManager==null) {
            throw new IllegalArgumentException("No parking spot manager found for vehicle type " + vehicleType);
        }
        return parkingSpotManager.park();
    }

    public ParkingSpot unpark(VehicleType vehicleType, ParkingSpot parkingSpot) {

        ParkingSpotManager parkingSpotManager =  managers.get(vehicleType);
        return parkingSpotManager.unpark(parkingSpot);
    }




}
