package com.example;

public class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;
    
    public CreditCardPayment(String cardNumber) { 
        this.cardNumber = cardNumber; 
    }
    
    @Override
    public void process(double amount) {
        System.out.println("Processing credit card: " + amount);
    }
}
