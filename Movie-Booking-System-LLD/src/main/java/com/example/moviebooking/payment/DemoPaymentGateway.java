package com.example.moviebooking.payment;

import java.math.BigDecimal;

/** Demo-only payment implementation. Replace with a real payment provider in production. */
public class DemoPaymentGateway implements PaymentGateway {
    @Override
    public boolean pay(String userId, BigDecimal amount) {
        System.out.println("Payment successful for " + userId + ": Rs. " + amount);
        return true;
    }
}
