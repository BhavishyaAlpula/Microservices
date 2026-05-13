package com.example.product_service.service;

import com.example.product_service.dto.ProductsDto;
import com.example.product_service.entity.Products;

import java.util.List;

public interface ProductsService {

    Products saveProduct(ProductsDto product);

    Products getProduct(Long id);

    List<Products> getAllProducts();

    Products updateProduct(Long id, ProductsDto productDto);

    String deleteProduct(Long id);


}
