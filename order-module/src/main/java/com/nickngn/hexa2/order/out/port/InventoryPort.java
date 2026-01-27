package com.nickngn.hexa2.order.out.port;

import com.nickngn.hexa2.core.result.Result;

public interface InventoryPort {
    Result<Boolean, String> checkStock(String sku, int quantity);

    Result<Boolean, String> decreaseStock(String sku, int quantity);
}
