package com.example.order_service.client;

import com.example.order_service.dto.InventoryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name= "inventory-service")
public interface InventoryClient {

    @GetMapping("/inventory/stock/{id}")
    public InventoryDto checkStock(@PathVariable Long id);

    @PostMapping("/inventory/reduce")
    public void reduceStock(@RequestBody InventoryDto dto);

}
