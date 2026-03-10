package com.blazemhan.bankingsystem.service;

import com.blazemhan.bankingsystem.dto.TransactionDto;
import com.blazemhan.bankingsystem.entity.Account;
import com.blazemhan.bankingsystem.entity.Transaction;
import com.blazemhan.bankingsystem.entity.User;
import com.blazemhan.bankingsystem.exception.ResourceNotFoundException;
import com.blazemhan.bankingsystem.repository.AccountRepository;
import com.blazemhan.bankingsystem.repository.TransactionRepository;
import com.blazemhan.bankingsystem.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;

    public TransactionService(TransactionRepository transactionRepository, UserRepository userRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }

    public List<Transaction> findTransactionByAccount(Account account) {
        return transactionRepository.findAllTransactionsForAccount(account);
    }
    public Page<TransactionDto> getAllTransactions(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("timestamp").descending());
        return transactionRepository.findAll(pageable).map(this::toDto);
    }


    public Page<TransactionDto> getMyTransactions(Authentication auth,int page, int size) {
        Account account = resolveAccountFromAuth(auth);
        Pageable pageable = PageRequest.of(page, size, Sort.by("timestamp").descending());

        return transactionRepository
                .findAllTransactionsForAccount(account, pageable)
                .map(this::toDto);
    }


    public Page<TransactionDto> getTransactionsByAccountNumber(String accountNumber, int page, int size) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        Pageable pageable = PageRequest.of(page, size, Sort.by("timestamp").descending());
        return transactionRepository.findAllTransactionsForAccount(account, pageable).map(this::toDto);
    }




    private TransactionDto toDto(Transaction t) {
        return TransactionDto.builder()
                .transactionId(t.getTransactionId())
                .type(t.getTransactionType().name())
                .amount(t.getAmount())
                .status(t.getStatus())
                .description(t.getDescription())
                .timestamp(t.getTimestamp())
                .sourceAccount(t.getSourceAccount() != null ? t.getSourceAccount().getAccountNumber() : null)
                .targetAccount(t.getTargetAccount() != null ? t.getTargetAccount().getAccountNumber() : null)
                .build();
    }

    private Account resolveAccountFromAuth(Authentication auth) {
        String email = auth.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));
        return accountRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("No account found for this user"));
    }
}
