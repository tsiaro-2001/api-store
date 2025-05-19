package com.dhi.store.service;

public class StripePayementService implements IPayementService {
    public void processPayment(int amount) {
        System.out.println("Stripe payment processed");
        System.out.println("Amount: " + amount);
    }
}
