package org.parkinglot;

import org.parkinglot.Entity.Vehicle;
import org.parkinglot.enums.VehicleType;
import org.parkinglot.lookupstrategy.RandomLookUpStrategy;
import org.parkinglot.parkinglot.*;
import org.parkinglot.payment.CashPayment;
import org.parkinglot.payment.Payment;
import org.parkinglot.pricing.CostComputation;
import org.parkinglot.pricing.FixedPricingStrategy;
import org.parkinglot.pricing.HourlyPricingStrategy;
import org.parkinglot.pricing.PricingStragegy;
import org.parkinglot.spotmanagers.ParkingSpotManager;
import org.parkinglot.spotmanagers.TwoWheelerSpotManager;
import org.parkinglot.ticket.Ticket;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@SpringBootApplication
public class ParkingLotApplication {

    public static void main(String[] args) {
        SpringApplication.run(ParkingLotApplication.class, args);

        List<ParkingSpot> spots = new ArrayList<>();
        for(int i=0;i<5;i++){
            ParkingSpot parkingSpot = new ParkingSpot("spot_"+i,true);
            spots.add(parkingSpot);
        }
        ParkingSpotManager parkingSpotManager = new TwoWheelerSpotManager(spots,new RandomLookUpStrategy());
        Vehicle vehicle = new Vehicle( VehicleType.TWO_WHEELER,"AP03 AX 1897");
        EntranceGate entranceGate = new EntranceGate();
        HashMap<VehicleType,ParkingSpotManager> hm = new HashMap<>();
        hm.put(VehicleType.TWO_WHEELER,parkingSpotManager);
        ParkingLevel parkingLevel = new ParkingLevel(1,hm);
        List<ParkingLevel> parkingLevels = new ArrayList<>();
        parkingLevels.add(parkingLevel);

        ParkingBuilding parkingBuilding = new ParkingBuilding(parkingLevels);
        Ticket ticket = entranceGate.enter(parkingBuilding,vehicle); // park vehicle

        ExitGate exitGate = new ExitGate(new CostComputation(new FixedPricingStrategy()));

        exitGate.vehicleExits(ticket,new CashPayment(),parkingBuilding);



    }

}
