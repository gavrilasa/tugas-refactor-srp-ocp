package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Sistem Pembayaran Online (Refactored - SOLID) ===\n");
        
        PaymentProcessor processor = new PaymentProcessor();
        
        System.out.println("1. Pembayaran dengan Credit Card:");
        PaymentStrategy creditCard = new CreditCardPayment("1234-5678-9012-3456");
        processor.executePayment(creditCard, 1500, "user@example.com");
        
        System.out.println("\n2. Pembayaran dengan PayPal:");
        PaymentStrategy paypal = new PayPalPayment("customer@paypal.com");
        processor.executePayment(paypal, 600, "customer@paypal.com");
        
        System.out.println("\n3. Pembayaran dengan Bank Transfer:");
        PaymentStrategy bankTransfer = new BankTransferPayment("9876543210");
        processor.executePayment(bankTransfer, 200, "user@example.com");
    }
}