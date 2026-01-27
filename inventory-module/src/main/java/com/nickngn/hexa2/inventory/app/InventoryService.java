package com.nickngn.hexa2.inventory.app;

import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.inventory.domain.InventoryItem;
import com.nickngn.hexa2.inventory.out.db.InventoryEntity;
import com.nickngn.hexa2.inventory.out.db.InventoryRepository;
import com.nickngn.hexa2.inventory.usecase.AdjustInventoryUseCase;
import com.nickngn.hexa2.inventory.usecase.CheckInventoryUseCase;
import com.nickngn.hexa2.inventory.usecase.model.AdjustStockCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class InventoryService implements CheckInventoryUseCase, AdjustInventoryUseCase {

    private final InventoryRepository inventoryRepository;

    @Override
    public Result<InventoryItem, String> getInventory(String sku) {
        Optional<InventoryEntity> entityOpt = inventoryRepository.findBySku(sku);
        if (entityOpt.isEmpty()) {
            return Result.err("Inventory item not found for SKU: " + sku);
        }
        return Result.ok(mapToDomain(entityOpt.get()));
    }

    @Override
    public Result<Boolean, String> hasStock(String sku, int quantity) {
        return getInventory(sku)
                .map(item -> item.getAvailableQuantity() >= quantity);
    }

    @Override
    @Transactional
    public Result<Boolean, String> adjustStock(AdjustStockCommand command) {
        InventoryEntity entity = inventoryRepository.findBySku(command.getSku())
                .orElse(InventoryEntity.builder()
                        .sku(command.getSku())
                        .quantity(0)
                        .reservedQuantity(0)
                        .build());

        int newQuantity = entity.getQuantity() + command.getQuantity();
        if (newQuantity < 0) {
            return Result.err("Cannot reduce stock below zero");
        }

        entity.setQuantity(newQuantity);
        inventoryRepository.save(entity);
        return Result.ok(true);
    }

    private InventoryItem mapToDomain(InventoryEntity entity) {
        return InventoryItem.builder()
                .sku(entity.getSku())
                .quantity(entity.getQuantity())
                .reservedQuantity(entity.getReservedQuantity())
                .build();
    }
}
