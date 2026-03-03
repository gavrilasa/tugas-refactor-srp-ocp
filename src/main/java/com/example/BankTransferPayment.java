package com.example;

public class BankTransferPayment implements PaymentStrategy {
    private String accountNo;
    
    public BankTransferPayment(String accountNo) { 
        this.accountNo = accountNo; 
    }

    @Override
    public void process(double amount) {
        System.out.println("Processing bank transfer: " + amount);
    }
}
