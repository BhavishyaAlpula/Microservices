package com.example.order_service.exception;

public class OrdersNotPresentException extends RuntimeException{
    public OrdersNotPresentException(String message) {
        super(message);
    }
}
