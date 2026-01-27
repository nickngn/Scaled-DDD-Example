package com.nickngn.hexa2.order.out.adapter;

import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.order.out.port.PaymentPort;
import com.nickngn.hexa2.payment.usecase.ProcessPaymentUseCase;
import com.nickngn.hexa2.payment.usecase.model.ProcessPaymentCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class PaymentAdapter implements PaymentPort {

    private final ProcessPaymentUseCase processPaymentUseCase;

    @Override
    public Result<Boolean, String> processPayment(String orderId, BigDecimal amount, String paymentMethod) {
        try {
            var result = processPaymentUseCase.processPayment(
                    ProcessPaymentCommand.builder()
                            .orderId(orderId)
                            .amount(amount)
                            .paymentMethod(paymentMethod)
                            .build());

            if (result.isOk()) {
                // If payment is successful (completed)
                return Result.ok(true);
            } else {
                return Result.err(result.unwrapErr());
            }
        } catch (Exception e) {
            return Result.err("Payment processing error: " + e.getMessage());
        }
    }
}
