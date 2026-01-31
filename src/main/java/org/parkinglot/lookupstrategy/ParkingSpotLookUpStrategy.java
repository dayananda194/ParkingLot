package org.parkinglot.lookupstrategy;

import org.parkinglot.parkinglot.ParkingSpot;

import java.util.List;

public interface ParkingSpotLookUpStrategy {

    ParkingSpot selectSpot(List<ParkingSpot> parkingSpotList);

}
