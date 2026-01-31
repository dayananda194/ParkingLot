package org.parkinglot.spotmanagers;

import lombok.Getter;
import lombok.Setter;
import org.parkinglot.lookupstrategy.ParkingSpotLookUpStrategy;
import org.parkinglot.parkinglot.ParkingSpot;

import java.util.List;

@Getter
@Setter
public class FourWheelerSpotManager extends ParkingSpotManager {

    public FourWheelerSpotManager(List<ParkingSpot> spots, ParkingSpotLookUpStrategy strategy) {
        super(spots, strategy);
    }

    /*
    *   has its own  list of four wheeler parking spots
    *   has its own lookup Strategy
    *   has its own lock to avoid concurrancy issues with other parking spots
    * */
    @Override
    public ParkingSpot park() {

        lock.lock();
        try{
            ParkingSpot freeSpot = lookUpStrategy.selectSpot(spots);
            if(freeSpot != null) {
                freeSpot.occupySpot();
                return freeSpot;
            }
            return null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
        }
    }

    @Override
    public ParkingSpot unpark(ParkingSpot spot) {
        return null;
    }

    @Override
    public boolean hasFreeSpot() {
        return false;
    }
}
