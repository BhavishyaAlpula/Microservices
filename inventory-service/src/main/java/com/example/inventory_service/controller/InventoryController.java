package com.example.inventory_service.controller;

import com.example.inventory_service.dto.InventoryDto;
import com.example.inventory_service.entity.Inventory;
import com.example.inventory_service.service.InventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/stock/{productId}")
    public Inventory checkStock(@PathVariable Long productId) {
        return inventoryService.isInStock(productId);
    }

    @PostMapping("/reduce")
    public void reduceStock(@RequestBody InventoryDto dto){
        inventoryService.reduceStock(dto);
    }

    @PostMapping("/add")
    public Inventory addInventory(@RequestBody InventoryDto inventoryDto){
        return inventoryService.addInventory(inventoryDto);
    }
}