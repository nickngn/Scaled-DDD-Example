package com.nickngn.hexa2.inventory.usecase;

import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.inventory.usecase.model.AdjustStockCommand;

public interface AdjustInventoryUseCase {
    Result<Boolean, String> adjustStock(AdjustStockCommand command);
}
