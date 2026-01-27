package com.nickngn.hexa2.payment.out.gateway;

import com.nickngn.hexa2.core.result.Result;
import java.math.BigDecimal;

public interface PaymentGateway {
    Result<Boolean, String> charge(BigDecimal amount, String paymentMethod, String description);
}
