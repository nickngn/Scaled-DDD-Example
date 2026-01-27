package com.nickngn.hexa2.payment.in.rest;

import com.nickngn.hexa2.payment.domain.Payment;
import com.nickngn.hexa2.payment.usecase.ProcessPaymentUseCase;
import com.nickngn.hexa2.payment.usecase.model.ProcessPaymentCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final ProcessPaymentUseCase processPaymentUseCase;

    @PostMapping
    public ResponseEntity<Payment> processPayment(@RequestBody ProcessPaymentCommand command) {
        var result = processPaymentUseCase.processPayment(command);
        if (result.isOk()) {
            return ResponseEntity.ok(result.unwrap());
        } else {
            return ResponseEntity.badRequest().build();
        }
    }
}
