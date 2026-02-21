package com.blazemhan.bankingsystem.entity;

import com.blazemhan.bankingsystem.enums.AccountType;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "accounts")
@Data
public class Account {
    @Id
    private String accountId;

    private String accountNumber;
    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    private BigDecimal balance;

    private Boolean isActive;

    private String currency;

    private LocalDateTime createdAt;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    public Account() {

    }

    @PrePersist
    public void generateId() {
        if(accountId == null) {
            accountId = UUID.randomUUID().toString();
        }
    }

}
