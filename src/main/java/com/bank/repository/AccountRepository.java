package com.bank.repository;

import com.bank.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account,Long>{
    // Find account using account number
    Optional<Account> findByAccountNumber(String accountNumber);
}
