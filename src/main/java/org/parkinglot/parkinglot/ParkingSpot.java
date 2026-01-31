package org.parkinglot.parkinglot;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ParkingSpot {

    String spotId;
    boolean free;

    public boolean isSpotFree(){
        return free;
    }

    public boolean occupySpot(){
        this.free = false;
        return false;
    }

    public boolean releaseSpot(String spotId){
        this.free = true;
        return true;
    }






}
