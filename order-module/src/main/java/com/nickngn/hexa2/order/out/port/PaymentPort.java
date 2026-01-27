package com.nickngn.hexa2.order.out.port;

import com.nickngn.hexa2.core.result.Result;
import java.math.BigDecimal;

public interface PaymentPort {
    Result<Boolean, String> processPayment(String orderId, BigDecimal amount, String paymentMethod);
}
