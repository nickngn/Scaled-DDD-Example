package com.nickngn.hexa2.inventory.usecase;

import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.inventory.domain.InventoryItem;

public interface CheckInventoryUseCase {
    Result<InventoryItem, String> getInventory(String sku);

    Result<Boolean, String> hasStock(String sku, int quantity);
}
