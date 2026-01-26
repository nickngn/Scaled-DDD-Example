package com.nickngn.hexa2.order.usecase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionOrderCommand extends PlaceOrderCommand {
    private String customerId;
    private List<OrderedItemCommand> items;
    private ShippingInfo shippingInfo;
    private PaymentInfo paymentInfo;
    private SubscriptionFrequency frequency;
    private LocalDate startDate;
    private LocalDate endDate;
    private int maxOccurrences;
    private String couponCode;
    private String orderNotes;

    public enum SubscriptionFrequency {
        WEEKLY,
        BIWEEKLY,
        MONTHLY,
        QUARTERLY
    }
}
