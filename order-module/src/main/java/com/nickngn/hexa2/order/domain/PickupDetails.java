package com.nickngn.hexa2.order.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PickupDetails {
    private String storeId;
    private LocalDateTime preferredPickupTime;
    private String pickupPersonName;
    private String pickupPersonPhone;
}
