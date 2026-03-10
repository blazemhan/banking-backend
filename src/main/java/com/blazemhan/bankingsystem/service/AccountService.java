package com.blazemhan.bankingsystem.service;

import com.blazemhan.bankingsystem.dto.*;
import com.blazemhan.bankingsystem.entity.Account;
import com.blazemhan.bankingsystem.entity.Transaction;
import com.blazemhan.bankingsystem.entity.User;
import com.blazemhan.bankingsystem.enums.AccountType;
import com.blazemhan.bankingsystem.enums.TransactionType;
import com.blazemhan.bankingsystem.exception.InsufficientBalanceException;
import com.blazemhan.bankingsystem.exception.ResourceNotFoundException;
import com.blazemhan.bankingsystem.exception.UnauthorizedAccountAccessException;
import com.blazemhan.bankingsystem.exception.UserAlreadyHasAccountException;
import com.blazemhan.bankingsystem.repository.AccountRepository;
import com.blazemhan.bankingsystem.repository.TransactionRepository;
import com.blazemhan.bankingsystem.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;


    public AccountService(AccountRepository accountRepository, UserRepository
            userRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;

    }


    public AccountResponse createAccount(User user) {
        if (accountRepository.existsByUser(user)) {
            throw new UserAlreadyHasAccountException("User already has an account");
        }

        Account account = new Account();
        account.setUser(user);
        account.setAccountType(AccountType.SAVINGS);
        account.setBalance(BigDecimal.ZERO);
        account.setIsActive(true);
        account.setAccountNumber(generateUniqueAccountNumber());
        account.setCreatedAt(LocalDateTime.now());
        account.setCurrency("NGN");
        accountRepository.save(account);

        return new AccountResponse("Account Created Successfully," +
                " Your new account number is " + account.getAccountNumber(),
                LocalDateTime.now());
    }

//    private String generateUniqueAccountNumber() {
//        // Simple generator for demo. In real apps, check DB for duplicates.
//        return String.valueOf((long) (Math.random() * 9000000000L) + 1000000000L);
//    }

    private String generateUniqueAccountNumber() {
        SecureRandom secureRandom = new SecureRandom();
        String number;
        do {
            long raw = (long) (secureRandom.nextLong() * 9_000_000_000L) + 1_000_000_000L;
            number = String.valueOf(raw);
        } while (accountRepository.existsByAccountNumber(number));
        return number;
    }

    @Transactional
    public TransferResponse transferFunds(TransferRequest request, Authentication auth) {

        String email = auth.getName();
        User user = userRepository.findByEmail(email).orElseThrow(()->
                new ResourceNotFoundException("User Not Found"));

        Optional<Account> account = accountRepository.findByUser(user);
        Account source = account.get();

        Account target = accountRepository.findByAccountNumber(request.getDestinationAccount()).orElseThrow(() ->
                new ResourceNotFoundException("Account doesn't exist"));

        if (source.getAccountNumber()
                .equals(target.getAccountNumber())) {
            throw new IllegalArgumentException("Cannot transfer to same account");
        }

        // 4️⃣ Ensure accounts are active
        if (!source.getIsActive() ||
                !target.getIsActive()) {
            throw new IllegalStateException("One of the accounts is not active");
        }

        if (source.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        source.setBalance(source.getBalance().subtract(request.getAmount()));
        target.setBalance(target.getBalance().add(request.getAmount()));
        accountRepository.save(source);
        accountRepository.save(target);

        Transaction transaction = Transaction.builder()
                .transactionId(UUID.randomUUID().toString())
                .transactionType(TransactionType.TRANSFER)
                .amount(request.getAmount())
                .sourceAccount(source)
                .targetAccount(target)
                .description(request.getDescription() != null ? request.getDescription() : "Transfer")
                .timestamp(LocalDateTime.now())
                .status("SUCCESS")
                .build();

        Transaction saved = transactionRepository.save(transaction);
        return new TransferResponse(
                saved.getTransactionId(),
                saved.getAmount(),
                saved.getStatus(),
                saved.getTimestamp(),
                source.getAccountNumber(),
                target.getAccountNumber()
        );


    }

    public BigDecimal getBalance(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
        return account.getBalance();
    }

    @Transactional
    public void deposit(DepositRequest request) {
        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        BigDecimal currentBalance = account.getBalance();
        BigDecimal newBalance = currentBalance.add(request.getAmount());
        account.setBalance(newBalance);
        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .transactionId(UUID.randomUUID().toString())
                .timestamp(LocalDateTime.now())
                .transactionType(TransactionType.DEPOSIT)
                .sourceAccount(null)
                .targetAccount(account)
                .status("SUCCESS")
                .description(request.getDescription() != null ? request.getDescription() : "Deposit")
                .amount(request.getAmount())
                .build();

        transactionRepository.save(transaction);

    }

    @Transactional
    public WithdrawalResponse withdraw(WithdrawRequest request, Authentication authentication) {

        // Resolve authenticated user and verify they own the account
        User user = resolveUser(authentication);
        Account account = resolveAccountByUser(user);

        if (!account.getAccountNumber().equals(request.getAccountNumber())) {
            throw new UnauthorizedAccountAccessException("You are not authorized to withdraw from this account");
        }

        if (!account.getIsActive()) {
            throw new IllegalStateException("Account is inactive");
        }


        BigDecimal currentBalance = account.getBalance();
        if (currentBalance.compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient funds for withdrawal");
        }

        // Update Balance
        BigDecimal newBalance = currentBalance.subtract(request.getAmount());
        account.setBalance(newBalance);
        accountRepository.save(account);

        // 4. Create Transaction Record
        Transaction transaction = Transaction.builder()
                .transactionId(UUID.randomUUID().toString())
                .transactionType(TransactionType.WITHDRAWAL) // Make sure this Enum exists
                .amount(request.getAmount())
                .sourceAccount(account)
                .targetAccount(null) // Cash out / External
                .description(request.getDescription() != null ? request.getDescription() : "Withdrawal")
                .timestamp(LocalDateTime.now())
                .status("SUCCESS")
                .build();

        Transaction saved =  transactionRepository.save(transaction);
         return new WithdrawalResponse(
                 saved.getTransactionId(),
                 saved.getStatus(),
                 saved.getAmount(),
                 saved.getTimestamp(),
                 account.getAccountNumber()
         );
    }

    private User resolveUser(Authentication auth) {
        String email = auth.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));
    }

    private Account resolveAccountByUser(User user) {
        return accountRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("No account found for this user"));
    }

    public List<AccountDto> getUserAccount(Authentication auth) {

        String email = auth.getName();
        User user = userRepository.findByEmail(email).orElseThrow(()->
                new ResourceNotFoundException("User not found"));

        Optional<Account> account = accountRepository.findByUser(user);
        Account acc = account.get();

        AccountDto dto = AccountDto.builder()
                .id(acc.getAccountId())
                .accountNumber(acc.getAccountNumber())
                .balance(acc.getBalance())
                .currency(acc.getCurrency())
                .type(acc.getAccountType().name())
                .createdAt(acc.getCreatedAt().toString())
                .build();

        return List.of(dto);


    }

    public UserResponse deactivateAccount(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber).
                orElseThrow(()-> new ResourceNotFoundException("Account not found"));

            account.setIsActive(false);
            accountRepository.save(account);
            return new UserResponse("User account deactivated Successfully",LocalDateTime.now());
    }

    public List<AccountDto> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(acc -> AccountDto.builder()
                        .id(acc.getAccountId())
                        .accountNumber(acc.getAccountNumber())
                        .balance(acc.getBalance())
                        .currency(acc.getCurrency())
                        .type(acc.getAccountType().name())
                        .createdAt(acc.getCreatedAt().toString())
                        .build())
                .toList();
    }




}
