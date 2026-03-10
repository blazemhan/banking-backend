package com.blazemhan.bankingsystem.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class WithdrawRequest {

    @NotNull
    @DecimalMin(value = "100.00", message = "Amount must be greater than 0")
    private BigDecimal amount;

    @NotBlank(message = "Account Number is required")
    private String accountNumber;

    private String description;
}
