package com.nickngn.hexa2.inventory.usecase.model;

public record CheckStockCommand(
        String productId,
        int quantity
) implements InventoryCommand {

    public CheckStockCommand {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("productId must not be null or blank");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be greater than zero");
        }
    }
}
