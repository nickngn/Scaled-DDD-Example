package com.nickngn.hexa2.order.usecase.model;

import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckoutCommand extends PlaceOrderCommand {
    private String customerId;
    private List<OrderedItemCommand> items;
    private ShippingInfo shippingInfo;
    private PaymentInfo paymentInfo;
    private String couponCode;
    private String orderNotes;
}
