package com.nickngn.hexa2.order.usecase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuestCheckoutCommand extends PlaceOrderCommand {
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private List<OrderedItemCommand> items;
    private ShippingInfo shippingInfo;
    private PaymentInfo paymentInfo;
    private String couponCode;
    private String orderNotes;
    private boolean subscribeToNewsletter;
}
