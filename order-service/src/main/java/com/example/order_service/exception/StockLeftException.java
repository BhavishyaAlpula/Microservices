package com.example.order_service.exception;

public class StockLeftException extends RuntimeException{

    public StockLeftException(String message) {
        super(message);
    }
}
