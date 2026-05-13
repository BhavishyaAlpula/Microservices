package com.example.product_service.controller;


import com.example.product_service.dto.ProductsDto;
import com.example.product_service.entity.Products;
import com.example.product_service.exception.NotFullDetailsException;
import com.example.product_service.service.ProductsService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductsController {

    private final ProductsService productsService;

    public ProductsController(ProductsService productsService) {
        this.productsService = productsService;
    }

    @PostMapping("/add")
    public Products createProducts(@RequestBody ProductsDto products) {
        System.out.println(products.getPrice());
        if(products.getName()==null|| products.getName().isBlank() || products.getDescription()==null||products.getDescription().isBlank()
                || products.getPrice()==null){
            throw new NotFullDetailsException("Enter full Details to save");
        }
        return productsService.saveProduct(products);
    }

    @GetMapping("/all")
    public List<Products> getAll() {
        return productsService.getAllProducts();
    }


    @GetMapping("get/{id}")
    public Products getProduct(@PathVariable Long id) {
        return productsService.getProduct(id);
    }

    @PutMapping("update/{id}")
    public Products updateProducts(@PathVariable Long id, @RequestBody ProductsDto productsDto) {
        return productsService.updateProduct(id, productsDto);
    }

    @DeleteMapping("delete/{id}")
    public void deleteProducts(@PathVariable Long id) {
        productsService.deleteProduct(id);

    }
}


