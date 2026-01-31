package org.parkinglot.spotmanagers;

import lombok.Getter;
import lombok.Setter;
import org.parkinglot.parkinglot.ParkingSpot;
import org.parkinglot.lookupstrategy.ParkingSpotLookUpStrategy;

import java.util.List;


@Getter
@Setter
public class TwoWheelerSpotManager extends ParkingSpotManager {

    /*
    *   Has its own Two_wheeler parking spots
    *   has its own lock
    *   has its own lookupStrategy
    * */
    public TwoWheelerSpotManager(List<ParkingSpot> spots, ParkingSpotLookUpStrategy lookUpStrategy) {
        super(spots, lookUpStrategy);
    }

    @Override
    public ParkingSpot park() {

        ParkingSpot freeSpot = this.lookUpStrategy.selectSpot(spots);
        if (freeSpot != null) {
            freeSpot.occupySpot();
            return freeSpot;
        }
        return null;
    }

    @Override
    public ParkingSpot unpark(ParkingSpot spot) {

       spot.setFree(false);
       return spot;
    }

    @Override
    public boolean hasFreeSpot() {
        ParkingSpot freeSpot = this.lookUpStrategy.selectSpot(spots);
        if (freeSpot != null) {
            return true;
        }
        return false;
    }
}
