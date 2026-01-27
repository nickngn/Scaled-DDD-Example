package com.nickngn.hexa2.inventory.usecase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdjustStockCommand {
    private String sku;
    private int quantity;
    // Positive to add, negative to remove (or handled by specific use cases)
    // For this simple implementation, let's say positive adds, negative removes.
}
