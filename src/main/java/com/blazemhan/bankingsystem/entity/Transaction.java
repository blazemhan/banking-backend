package com.blazemhan.bankingsystem.entity;

import com.blazemhan.bankingsystem.enums.TransactionType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Builder
@Table(name = "transactions")
@Getter
@Setter
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal amount;

    private String description;

    private String transactionId;

    private LocalDateTime timestamp;

    @ManyToOne
    @JoinColumn(name = "source_account_id")
    private Account sourceAccount;
    @ManyToOne
    private Account targetAccount;

    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;
    private String status;

    public Transaction() {

    }

    public Transaction(Long id, BigDecimal amount, String description, String transactionId, LocalDateTime timestamp, Account sourceAccountNumber,
                       Account targetAccount, TransactionType transactionType, String status) {
        this.id = id;
        this.amount = amount;
        this.description = description;
        this.transactionId = transactionId;
        this.timestamp = timestamp;
        this.sourceAccount = sourceAccountNumber;
        this.targetAccount = targetAccount;
        this.transactionType = transactionType;
        this.status = status;
    }

//    @PrePersist
//    public void generateId() {
//        if(this.transactionId == null) {
//            this.transactionId = UUID.randomUUID().toString();
//        }
//    }


}
