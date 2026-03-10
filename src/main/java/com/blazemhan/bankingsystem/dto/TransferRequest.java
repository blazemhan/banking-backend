package com.blazemhan.bankingsystem.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransferRequest {

    @NotBlank(message = "Account number is required")
    private String destinationAccount;

    @DecimalMin(value = "100.00", message = "Amount must be greater than 100")
    @NotNull(message = "Amount is required")
    private BigDecimal amount;

    private String description;



}
