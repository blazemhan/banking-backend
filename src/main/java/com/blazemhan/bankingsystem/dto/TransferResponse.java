package com.blazemhan.bankingsystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransferResponse(
        String transactionId,
        BigDecimal amount,
        String status,
        LocalDateTime timestamp,
        String sourceAccount,
        String destinationAccount
) {

}