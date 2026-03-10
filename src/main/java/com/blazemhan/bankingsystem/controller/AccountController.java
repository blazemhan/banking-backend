package com.blazemhan.bankingsystem.controller;

import com.blazemhan.bankingsystem.dto.*;
import com.blazemhan.bankingsystem.entity.Transaction;
import com.blazemhan.bankingsystem.entity.User;
import com.blazemhan.bankingsystem.enums.AccountType;
import com.blazemhan.bankingsystem.exception.ResourceNotFoundException;
import com.blazemhan.bankingsystem.repository.UserRepository;
import com.blazemhan.bankingsystem.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/v1/api/accounts")
public class AccountController {

    private final AccountService accountService;
    private final UserRepository userRepository;

    public AccountController(AccountService accountService, UserRepository userRepository) {
        this.accountService = accountService;
        this.userRepository = userRepository;
    }
    @PostMapping("/create-account")
    public ResponseEntity<AccountResponse> createAccount(Authentication auth){

        String email = auth.getName();
        User user = userRepository.findByEmail(email).orElseThrow(()->
                new ResourceNotFoundException("User not found"));
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.createAccount(user));


    }
    @GetMapping()
    public ResponseEntity<List<AccountDto>> getUserAccounts(Authentication auth){
        List<AccountDto> accounts = accountService.getUserAccount(auth);
        return ResponseEntity.ok(accounts);
    }
    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(@RequestBody DepositRequest request){
        accountService.deposit(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> transfer(Authentication auth, @RequestBody TransferRequest request){
      //Transaction transaction = accountService.transferFunds(request, auth);
        return ResponseEntity.ok(accountService.transferFunds(request, auth));
    }
    @PostMapping("/withdraw")
    public ResponseEntity<WithdrawalResponse> withdraw(Authentication auth, @RequestBody WithdrawRequest request){
        return ResponseEntity.ok(accountService.withdraw(request, auth));
    }

    @GetMapping("/all")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<List<AccountDto>> getAllAccounts(){
        return ResponseEntity.ok(accountService.getAllAccounts());
    }
}
