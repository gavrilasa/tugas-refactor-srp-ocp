package com.example;

public class PayPalPayment implements PaymentStrategy {
    private String email;
    
    public PayPalPayment(String email) { 
        this.email = email; 
    }

    @Override
    public void process(double amount) {
        System.out.println("Processing PayPal: " + amount);
    }
}
