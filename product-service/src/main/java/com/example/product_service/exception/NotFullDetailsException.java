package com.example.product_service.exception;

public class NotFullDetailsException extends RuntimeException{

    public NotFullDetailsException(String message) {
        super(message);
    }
}
