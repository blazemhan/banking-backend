package com.blazemhan.bankingsystem.service;

import com.blazemhan.bankingsystem.entity.Account;
import com.blazemhan.bankingsystem.entity.Transaction;
import com.blazemhan.bankingsystem.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<Transaction> findTransactionByAccount(Account account) {
        return transactionRepository.findAllTransactionsForAccount(account);
    }


}
