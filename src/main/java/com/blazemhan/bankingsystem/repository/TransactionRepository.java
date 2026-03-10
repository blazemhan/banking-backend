package com.blazemhan.bankingsystem.repository;

import com.blazemhan.bankingsystem.entity.Account;
import com.blazemhan.bankingsystem.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    @Query("SELECT t FROM Transaction t WHERE t.sourceAccount = :acct OR t.targetAccount = :acct ORDER BY t.timestamp DESC")
    List<Transaction> findAllTransactionsForAccount(@Param("acct") Account acct);

    @Query("SELECT t FROM Transaction t WHERE t.sourceAccount = :account OR t.targetAccount = :account")
    Page<Transaction> findAllTransactionsForAccount(@Param("account") Account account, Pageable pageable);

}