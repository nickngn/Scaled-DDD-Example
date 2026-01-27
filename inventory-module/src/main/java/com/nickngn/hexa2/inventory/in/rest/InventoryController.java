package com.nickngn.hexa2.inventory.in.rest;

import com.nickngn.hexa2.inventory.domain.InventoryItem;
import com.nickngn.hexa2.inventory.usecase.AdjustInventoryUseCase;
import com.nickngn.hexa2.inventory.usecase.CheckInventoryUseCase;
import com.nickngn.hexa2.inventory.usecase.model.AdjustStockCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final CheckInventoryUseCase checkInventoryUseCase;
    private final AdjustInventoryUseCase adjustInventoryUseCase;

    @GetMapping("/{sku}")
    public ResponseEntity<InventoryItem> getInventory(@PathVariable String sku) {
        var result = checkInventoryUseCase.getInventory(sku);
        if (result.isOk()) {
            return ResponseEntity.ok(result.unwrap());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/adjust")
    public ResponseEntity<String> adjustStock(@RequestBody AdjustStockCommand command) {
        var result = adjustInventoryUseCase.adjustStock(command);
        if (result.isOk()) {
            return ResponseEntity.ok("Stock adjusted");
        } else {
            return ResponseEntity.badRequest().body(result.unwrapErr());
        }
    }
}
