package com.blazemhan.bankingsystem.controller;

import com.blazemhan.bankingsystem.dto.TransactionDto;
import com.blazemhan.bankingsystem.service.TransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }


    @GetMapping("/my")
    public ResponseEntity<org.springframework.data.domain.Page<TransactionDto>> getMyTransactions(
            Authentication auth,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<TransactionDto> transactions = transactionService.getMyTransactions(auth, page, size);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/admin/all")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Page<TransactionDto>> getAllTransactions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<TransactionDto> transactions = transactionService.getAllTransactions(page, size);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/admin/account/{accountNumber}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Page<TransactionDto>> getTransactionsByAccount(
            @PathVariable String accountNumber,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<TransactionDto> transactions = transactionService.getTransactionsByAccountNumber(accountNumber, page, size);
        return ResponseEntity.ok(transactions);
    }

}
