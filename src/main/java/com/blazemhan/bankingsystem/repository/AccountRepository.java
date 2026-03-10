package com.blazemhan.bankingsystem.repository;

import com.blazemhan.bankingsystem.entity.Account;
import com.blazemhan.bankingsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, String> {

    Optional<Account> findByAccountNumber(String accountNumber);

    Optional<Account> findByUser(User user);

    boolean existsByUser(User user);

    boolean existsByAccountNumber(String accountNumber);
}