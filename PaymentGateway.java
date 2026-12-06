package com.example.moviebooking.payment;

import java.math.BigDecimal;

public interface PaymentGateway {
    boolean pay(String userId, BigDecimal amount);
}
