package com.motherhood.dto;

public class SupportRequestDTO {

    private String message;

    // Default Constructor
    public SupportRequestDTO() {
    }

    // Parameterized Constructor
    public SupportRequestDTO(String message) {
        this.message = message;
    }

    // Getter
    public String getMessage() {
        return message;
    }

    // Setter
    public void setMessage(String message) {
        this.message = message;
    }
}