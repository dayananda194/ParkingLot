package org.parkinglot.payment;

public class UpiPayment implements Payment{


    @Override
    public void pay(double amount) {

        System.out.println(amount +" paid successfully through upi payment method" );
    }
}
