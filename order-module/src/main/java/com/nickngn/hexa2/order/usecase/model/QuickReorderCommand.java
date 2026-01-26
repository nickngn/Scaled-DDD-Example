package com.nickngn.hexa2.order.usecase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuickReorderCommand extends PlaceOrderCommand {
    private String customerId;
    private String previousOrderId;
    private boolean useSameShippingAddress;
    private boolean useSamePaymentMethod;
    private ShippingInfo overrideShippingInfo;
    private PaymentInfo overridePaymentInfo;
}
