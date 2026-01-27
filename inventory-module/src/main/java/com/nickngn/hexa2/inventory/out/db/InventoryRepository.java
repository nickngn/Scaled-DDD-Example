package com.nickngn.hexa2.inventory.out.db;

import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<InventoryEntity, String> {
    java.util.Optional<InventoryEntity> findBySku(String sku);
}
