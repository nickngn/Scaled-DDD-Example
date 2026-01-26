package com.nickngn.hexa2.order.out.db;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class PickupDetailsEmbeddable {
    @Column(name = "store_id")
    private String storeId;

    @Column(name = "preferred_pickup_time")
    private LocalDateTime preferredPickupTime;

    @Column(name = "pickup_person_name")
    private String pickupPersonName;

    @Column(name = "pickup_person_phone")
    private String pickupPersonPhone;
}
