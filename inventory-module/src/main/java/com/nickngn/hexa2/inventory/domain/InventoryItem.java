package com.nickngn.hexa2.inventory.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryItem {
    private String sku;
    private int quantity;
    private int reservedQuantity;

    public int getAvailableQuantity() {
        return quantity - reservedQuantity;
    }

    public void increaseStock(int amount) {
        this.quantity += amount;
    }

    public void decreaseStock(int amount) {
        if (getAvailableQuantity() < amount) {
            throw new IllegalArgumentException("Insufficient stock");
        }
        this.quantity -= amount;
    }
}
