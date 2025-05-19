package com.dhi.store.service;

public class PaypalPayementService implements IPayementService {
    public void processPayment(int amount) {
        System.out.println("Paypal payment processed");
        System.out.println("Amount: " + amount);
    }
}
