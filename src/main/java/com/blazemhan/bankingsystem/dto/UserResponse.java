package com.blazemhan.bankingsystem.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class UserResponse {
    private String token;
    private String message;
    private LocalDateTime timestamp;

    public UserResponse(String message, LocalDateTime timestamp) {
        this.message = message;
        this.timestamp = timestamp;
    }

    public UserResponse(String token, String message, LocalDateTime timestamp) {
        this.token = token;
        this.message = message;
        this.timestamp = timestamp;
    }
}
