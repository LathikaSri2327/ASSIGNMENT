package com.movieticket.factory;

import com.movieticket.enums.PaymentMethod;
import com.movieticket.strategy.CardPayment;
import com.movieticket.strategy.CashPayment;
import com.movieticket.strategy.PaymentStrategy;
import com.movieticket.strategy.UpiPayment;

public class PaymentFactory {
    public static PaymentStrategy getStrategy(PaymentMethod method) {
        return switch (method) {
            case UPI -> new UpiPayment();
            case CARD -> new CardPayment();
            case CASH -> new CashPayment();
        };
    }
}
