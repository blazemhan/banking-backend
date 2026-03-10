package com.blazemhan.bankingsystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record WithdrawalResponse (

     String transactionId,
     String status,
    BigDecimal amount,
    LocalDateTime timestamp,
    String sourceAccount
){


}

