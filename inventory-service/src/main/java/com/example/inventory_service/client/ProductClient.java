package com.example.inventory_service.client;

import com.example.inventory_service.dto.ProductsDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="product-service")
public interface ProductClient {

    @GetMapping("/products/get/{id}")
    public ProductsDto getProduct(@PathVariable Long id);
}
