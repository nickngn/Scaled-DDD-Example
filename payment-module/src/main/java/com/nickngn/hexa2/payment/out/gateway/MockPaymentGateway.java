package com.nickngn.hexa2.payment.out.gateway;

import com.nickngn.hexa2.core.result.Result;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class MockPaymentGateway implements PaymentGateway {
    @Override
    public Result<Boolean, String> charge(BigDecimal amount, String paymentMethod, String description) {
        // Simple mock: fail if amount is greater than 10000, else succeed
        if (amount.compareTo(new BigDecimal("10000")) > 0) {
            return Result.err("Amount exceeds limit");
        }
        return Result.ok(true);
    }
}
