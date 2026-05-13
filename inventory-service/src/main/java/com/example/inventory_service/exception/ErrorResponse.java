package com.example.inventory_service.exception;

import java.time.LocalDateTime;

public class ErrorResponse {

    public String message;
    public int status;
    public LocalDateTime localDateTime;

    public ErrorResponse(String message, int status) {
        this.message = message;
        this.status = status;
        this.localDateTime=LocalDateTime.now();
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }
}
