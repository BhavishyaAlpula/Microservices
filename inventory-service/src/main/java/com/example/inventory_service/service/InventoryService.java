package com.example.inventory_service.service;

import com.example.inventory_service.dto.InventoryDto;
import com.example.inventory_service.entity.Inventory;

public interface InventoryService {

    Inventory isInStock(Long productId);

    void reduceStock(InventoryDto dto);

    Inventory addInventory(InventoryDto inventoryDto);
}
