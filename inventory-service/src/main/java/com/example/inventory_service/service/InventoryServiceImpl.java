package com.example.inventory_service.service;

import com.example.inventory_service.client.ProductClient;
import com.example.inventory_service.dto.InventoryDto;
import com.example.inventory_service.entity.Inventory;
import com.example.inventory_service.exception.ProductNotPresentException;
import com.example.inventory_service.repository.InventoryRepository;
import org.springframework.stereotype.Service;

@Service
public class InventoryServiceImpl implements InventoryService{

    private final InventoryRepository inventoryRepo;
    private final ProductClient productClient;

    public InventoryServiceImpl(InventoryRepository inventoryRepo,ProductClient productClient) {
        this.inventoryRepo = inventoryRepo;
        this.productClient = productClient;
    }

    public Inventory getProductById(Long productId) {
        return inventoryRepo.findByProductId(productId)
                .orElseThrow(() -> new ProductNotPresentException("Product Not Present"));
    }
    @Override
    public Inventory isInStock(Long productId) {
        Inventory inventory = getProductById(productId);
        return inventory;
    }

    @Override
    public void reduceStock(InventoryDto dto) {
        Inventory inv = getProductById(dto.getProductId());

        inv.setProductId(dto.getProductId());
        inv.setQuantity(dto.getQuantity());

        inventoryRepo.save(inv);
    }

    @Override
    public Inventory addInventory(InventoryDto inventoryDto) {
       productClient.getProduct(inventoryDto.getProductId());

       Inventory inv=new Inventory();
       inv.setProductId(inventoryDto.getProductId());
       inv.setQuantity(inventoryDto.getQuantity());

       return inventoryRepo.save(inv);
    }
}
