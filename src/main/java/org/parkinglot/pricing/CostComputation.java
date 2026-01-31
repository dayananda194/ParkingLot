package org.parkinglot.pricing;

import org.parkinglot.ticket.Ticket;

public class CostComputation {

        PricingStragegy pricingStragegy ;

        public CostComputation(PricingStragegy pricingStragegy) {
            this.pricingStragegy = pricingStragegy;
        }

        public double findCostComputation(Ticket ticket){

            return pricingStragegy.calculatePrice(ticket);
        }

}
