package com.nickngn.hexa2.order.usecase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlaceOrderFromCartCommand extends PlaceOrderCommand {
    private String customerId;
    private String cartId;
    private ShippingInfo shippingInfo;
    private PaymentInfo paymentInfo;
    private String couponCode;
    private String orderNotes;
}
