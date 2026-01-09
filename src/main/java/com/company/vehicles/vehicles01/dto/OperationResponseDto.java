package com.company.vehicles.vehicles01.dto;

public class OperationResponseDto {
    private String message;

    public OperationResponseDto(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}