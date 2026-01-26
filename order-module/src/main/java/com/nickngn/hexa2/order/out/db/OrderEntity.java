package com.nickngn.hexa2.order.out.db;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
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
@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_type", nullable = false)
    private OrderType orderType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    @Column(name = "customer_id")
    private String customerId;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @JoinColumn(name = "order_id")
    private List<ItemEntity> items;

    // Pricing
    @Column(precision = 19, scale = 4)
    private BigDecimal subtotal;

    @Column(name = "shipping_cost", precision = 19, scale = 4)
    private BigDecimal shippingCost;

    @Column(name = "tax_amount", precision = 19, scale = 4)
    private BigDecimal taxAmount;

    @Column(name = "discount_amount", precision = 19, scale = 4)
    private BigDecimal discountAmount;

    @Column(name = "total_amount", precision = 19, scale = 4)
    private BigDecimal totalAmount;

    @Column(name = "coupon_code")
    private String couponCode;

    // Embedded details
    @Embedded
    private ShippingDetailsEmbeddable shippingDetails;

    @Embedded
    private PaymentDetailsEmbeddable paymentDetails;

    @Embedded
    private PickupDetailsEmbeddable pickupDetails;

    @Embedded
    private SubscriptionDetailsEmbeddable subscriptionDetails;

    // References
    @Column(name = "previous_order_id")
    private String previousOrderId;

    @Column(name = "cart_id")
    private String cartId;

    @Column(name = "order_notes")
    private String orderNotes;

    // Timestamps
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum OrderType {
        STANDARD,
        GUEST,
        REORDER,
        IN_STORE_PICKUP,
        SUBSCRIPTION
    }

    public enum OrderStatus {
        PENDING,
        CONFIRMED,
        PROCESSING,
        SHIPPED,
        READY_FOR_PICKUP,
        COMPLETED,
        CANCELLED,
        REFUNDED
    }
}
