package com.example;

public class TransactionLogger {
    public void log(String type, double amount) {
        System.out.println("Updating log: " + type + " - " + amount);
    }
}
