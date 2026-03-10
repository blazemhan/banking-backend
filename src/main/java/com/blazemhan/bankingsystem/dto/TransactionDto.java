package com.blazemhan.bankingsystem.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
@Builder
public class TransactionDto {
    private String transactionId;
    private String type;
    private BigDecimal amount;
    private String status;
    private String description;
    private LocalDateTime timestamp;
    private String sourceAccount;
    private String targetAccount;
}
