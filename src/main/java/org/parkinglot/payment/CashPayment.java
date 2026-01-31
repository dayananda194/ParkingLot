package org.parkinglot.payment;

public class CashPayment implements Payment {


    @Override
    public void pay(double amount) {
        System.out.println(amount +" paid via cash successfully");
    }
}
