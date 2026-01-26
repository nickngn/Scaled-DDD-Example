package com.nickngn.hexa2.order.usecase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InStorePickupOrderCommand extends PlaceOrderCommand {
    private String customerId;
    private List<OrderedItemCommand> items;
    private String storeId;
    private LocalDateTime preferredPickupTime;
    private String pickupPersonName;
    private String pickupPersonPhone;
    private PaymentInfo paymentInfo;
    private String couponCode;
    private String orderNotes;
}
