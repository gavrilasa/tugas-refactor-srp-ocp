package com.example;

public class PaymentProcessor {
    private DiscountCalculator discountCalc = new DiscountCalculator();
    private NotificationService notifier = new NotificationService();
    private TransactionLogger logger = new TransactionLogger();

    public void executePayment(PaymentStrategy strategy, double amount, String email) {
        double finalAmount = discountCalc.applyDiscount(amount);
        strategy.process(finalAmount);
        logger.log(strategy.getClass().getSimpleName(), finalAmount);
        notifier.sendEmailReceipt(email, finalAmount);
    }
}
