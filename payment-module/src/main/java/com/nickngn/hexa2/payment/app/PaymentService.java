package com.nickngn.hexa2.payment.app;

import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.payment.domain.Payment;
import com.nickngn.hexa2.payment.domain.PaymentStatus;
import com.nickngn.hexa2.payment.out.db.PaymentEntity;
import com.nickngn.hexa2.payment.out.db.PaymentRepository;
import com.nickngn.hexa2.payment.out.gateway.PaymentGateway;
import com.nickngn.hexa2.payment.usecase.ProcessPaymentUseCase;
import com.nickngn.hexa2.payment.usecase.model.ProcessPaymentCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PaymentService implements ProcessPaymentUseCase {

    private final PaymentRepository paymentRepository;
    private final PaymentGateway paymentGateway;

    @Override
    @Transactional
    public Result<Payment, String> processPayment(ProcessPaymentCommand command) {
        // 1. Call external gateway
        Result<Boolean, String> chargeResult = paymentGateway.charge(
                command.getAmount(),
                command.getPaymentMethod(),
                "Order " + command.getOrderId());

        PaymentStatus status = chargeResult.isOk() ? PaymentStatus.COMPLETED : PaymentStatus.FAILED;

        // 2. Save payment record
        PaymentEntity entity = PaymentEntity.builder()
                .orderId(command.getOrderId())
                .amount(command.getAmount())
                .status(status)
                .build();

        paymentRepository.save(entity);

        if (chargeResult.isErr()) {
            return Result.err("Payment failed: " + chargeResult.unwrapErr());
        }

        return Result.ok(mapToDomain(entity));
    }

    private Payment mapToDomain(PaymentEntity entity) {
        return Payment.builder()
                .id(entity.getId())
                .orderId(entity.getOrderId())
                .amount(entity.getAmount())
                .status(entity.getStatus())
                .transactionDate(entity.getTransactionDate())
                .build();
    }
}
