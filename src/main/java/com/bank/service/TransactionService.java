package com.bank.service;

import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.repository.AccountRepository;
import com.bank.repository.TransactionRepository;
import com.bank.exception.AccountNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    // =====================================
    // Transfer Money
    // =====================================
    public Transaction transferMoney(String fromAccountNumber,
                                     String toAccountNumber,
                                     double amount) {

        // Validate amount
        if (amount <= 0) {
            throw new RuntimeException("Transfer amount must be greater than zero");
        }
        // Find sender account
        Account fromAccount = accountRepository
                .findByAccountNumber(fromAccountNumber)
                .orElseThrow(() ->
                        new AccountNotFoundException("Sender account not found"));

        // Find receiver account
        Account toAccount = accountRepository
                .findByAccountNumber(toAccountNumber)
                .orElseThrow(() ->
                        new AccountNotFoundException("Receiver account not found"));

        // Check sufficient balance
        if (fromAccount.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        // Deduct from sender
        fromAccount.setBalance(
                fromAccount.getBalance() - amount
        );

        // Add to receiver
        toAccount.setBalance(
                toAccount.getBalance() + amount
        );

        // Save updated accounts
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        // Create transaction record
        Transaction transaction = new Transaction();


        transaction.setFromAccount(fromAccountNumber);
        transaction.setToAccount(toAccountNumber);
        transaction.setAmount(amount);
        transaction.setTransactionType("TRANSFER");
        transaction.setStatus("SUCCESS");
        transaction.setTransactionDate(LocalDateTime.now());
        return transactionRepository.save(transaction);
    }

    // =====================================
    // Get Transaction History
    // =====================================
    public List<Transaction> getTransactionHistory(String accountNumber) {

        return transactionRepository
                .findByFromAccount(accountNumber);

    }

    // ================================
// Delete Transaction
// ================================
    public void deleteTransaction(Long id) {

        Transaction transaction =
                transactionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Transaction not found"
                                ));

        transactionRepository.delete(transaction);
    }

}
