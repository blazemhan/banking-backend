package com.blazemhan.bankingsystem.dto;

import java.time.LocalDateTime;

public record AccountResponse(String message, LocalDateTime createdAt) {
}
