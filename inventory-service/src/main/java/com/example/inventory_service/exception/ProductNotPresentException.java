package com.example.inventory_service.exception;

public class ProductNotPresentException extends RuntimeException{
    public ProductNotPresentException(String message) {
        super(message);
    }
}
