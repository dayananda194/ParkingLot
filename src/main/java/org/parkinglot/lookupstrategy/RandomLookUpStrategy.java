package org.parkinglot.lookupstrategy;

import org.parkinglot.parkinglot.ParkingSpot;

import java.util.List;

public class RandomLookUpStrategy implements ParkingSpotLookUpStrategy {

    @Override
    public ParkingSpot selectSpot(List<ParkingSpot> parkingSpotList) {

        for(ParkingSpot spot : parkingSpotList) {
            if(spot.isSpotFree()){
                return spot;
            }
        }
        return null;
    }
}
