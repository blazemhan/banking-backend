package com.blazemhan.bankingsystem.dto;

import com.blazemhan.bankingsystem.entity.Account;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AccountDto {

    private String id;
    private String accountNumber;
    private BigDecimal balance;
    private String type;
    private String currency;
    private String createdAt;

//    public AccountDto(Account account){
//        this.id = account.getAccountId();
//        this.accountNumber = account.getAccountNumber();
//        this.balance = account.getBalance();
//    }


}
