package com.nickngn.hexa2.order.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private String id;
    private OrderType orderType;
    private OrderStatus status;

    // Customer info
    private String customerId;

    // Order items
    private List<OrderedItem> items;

    // Pricing
    private BigDecimal subtotal;
    private BigDecimal shippingCost;
    private BigDecimal taxAmount;
    private BigDecimal discountAmount;
    private BigDecimal totalAmount;
    private String couponCode;

    // Shipping, Payment, Pickup, Subscription details
    private ShippingDetails shippingDetails;
    private PaymentDetails paymentDetails;
    private PickupDetails pickupDetails;
    private SubscriptionDetails subscriptionDetails;

    // Reorder reference
    private String previousOrderId;

    // Cart reference
    private String cartId;

    // Additional info
    private String orderNotes;

    // Timestamps
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
