package com.nickngn.hexa2.inventory.usecase;

import com.nickngn.hexa2.inventory.usecase.model.CheckStockCommand;

public interface InventoryUseCase {

    boolean checkStock(CheckStockCommand command);
}
