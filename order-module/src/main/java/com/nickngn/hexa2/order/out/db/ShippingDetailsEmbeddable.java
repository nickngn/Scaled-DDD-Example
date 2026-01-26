package com.nickngn.hexa2.order.out.db;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class ShippingDetailsEmbeddable {
    @Column(name = "shipping_recipient_name")
    private String recipientName;

    @Column(name = "shipping_phone_number")
    private String phoneNumber;

    @Column(name = "shipping_address_line1")
    private String addressLine1;

    @Column(name = "shipping_address_line2")
    private String addressLine2;

    @Column(name = "shipping_city")
    private String city;

    @Column(name = "shipping_state")
    private String state;

    @Column(name = "shipping_postal_code")
    private String postalCode;

    @Column(name = "shipping_country")
    private String country;

    @Column(name = "shipping_method")
    private String shippingMethod;

    @Column(name = "delivery_instructions")
    private String deliveryInstructions;
}
