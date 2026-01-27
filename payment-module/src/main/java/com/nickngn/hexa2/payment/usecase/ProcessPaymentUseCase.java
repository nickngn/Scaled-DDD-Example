package com.nickngn.hexa2.payment.usecase;

import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.payment.domain.Payment;
import com.nickngn.hexa2.payment.usecase.model.ProcessPaymentCommand;

public interface ProcessPaymentUseCase {
    Result<Payment, String> processPayment(ProcessPaymentCommand command);
}
