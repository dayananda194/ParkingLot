package org.parkinglot.spotmanagers;

import org.parkinglot.parkinglot.ParkingSpot;
import org.parkinglot.lookupstrategy.ParkingSpotLookUpStrategy;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;



public abstract class ParkingSpotManager {


    public List<ParkingSpot> spots;

    public ParkingSpotLookUpStrategy lookUpStrategy;

    public final ReentrantLock lock = new ReentrantLock(true);

    public ParkingSpotManager(List<ParkingSpot> spots,ParkingSpotLookUpStrategy strategy){
        this.spots = spots;
        this.lookUpStrategy = strategy;

    }

    public abstract ParkingSpot park();

    public abstract ParkingSpot unpark(ParkingSpot spot);

    public abstract boolean hasFreeSpot();

}
