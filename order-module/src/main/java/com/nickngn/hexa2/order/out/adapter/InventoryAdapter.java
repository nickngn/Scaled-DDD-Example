package com.nickngn.hexa2.order.out.adapter;

import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.inventory.usecase.AdjustInventoryUseCase;
import com.nickngn.hexa2.inventory.usecase.CheckInventoryUseCase;
import com.nickngn.hexa2.inventory.usecase.model.AdjustStockCommand;
import com.nickngn.hexa2.order.out.port.InventoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryAdapter implements InventoryPort {

    private final CheckInventoryUseCase checkInventoryUseCase;
    private final AdjustInventoryUseCase adjustInventoryUseCase;

    @Override
    public Result<Boolean, String> checkStock(String sku, int quantity) {
        return checkInventoryUseCase.hasStock(sku, quantity);
    }

    @Override
    public Result<Boolean, String> decreaseStock(String sku, int quantity) {
        // Decrease by passing negative quantity (if adjust accepts negative)
        // OR as defined in the plan, usually decrease is negative adjustment
        return adjustInventoryUseCase.adjustStock(
                AdjustStockCommand.builder()
                        .sku(sku)
                        .quantity(-quantity)
                        .build());
    }
}
