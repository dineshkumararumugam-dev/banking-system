package com.bank.repository;

import com.bank.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface TransactionRepository extends JpaRepository<Transaction, Long>{

    // Get all transactions for a specific account
    List<Transaction> findByFromAccount(String fromAccount);

    // Get all transactions received by an account
    List<Transaction> findByToAccount(String toAccount);

}
