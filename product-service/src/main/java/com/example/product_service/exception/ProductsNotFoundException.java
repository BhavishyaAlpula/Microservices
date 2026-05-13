package com.example.product_service.exception;

public class ProductsNotFoundException extends RuntimeException{

    public ProductsNotFoundException(String message) {
        super(message);
    }
}
