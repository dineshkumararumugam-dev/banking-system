package com.bank.service;

import com.bank.model.Account;
import com.bank.repository.AccountRepository;
import com.bank.exception.AccountNotFoundException;

import com.bank.util.AccountNumberGenerator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    // ================================
    // Create Account
    // ================================
    public Account createAccount(Account account) {

       /* method 1 for Simple Fast No extra class UUID feature*/

        // Generate unique account number
        /*
        String accountNumber = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 10);*/

        //Better architecture Reusable Cleaner design generate account number with separate class


        String accountNumber =
                AccountNumberGenerator.generateAccountNumber();

        account.setAccountNumber(accountNumber);

        account.setCreatedAt(LocalDateTime.now());

        // Initial balance validation
        if (account.getBalance() < 0) {
            throw new RuntimeException("Initial balance cannot be negative");
        }

        return accountRepository.save(account);
    }

    // ================================
    // Deposit Money
    // ================================
    public Account deposit(String accountNumber, double amount) {

        if (amount <= 0) {
            throw new RuntimeException("Deposit amount must be greater than zero");
        }

        Account account = accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        account.setBalance(account.getBalance() + amount);

        return accountRepository.save(account);
    }

    // ================================
    // Withdraw Money
    // ================================
    public Account withdraw(String accountNumber, double amount) {

        if (amount <= 0) {
            throw new RuntimeException("Withdraw amount must be greater than zero");
        }

        Account account = accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);

        return accountRepository.save(account);
    }

    // ================================
    // Check Balance
    // ================================
    public double checkBalance(String accountNumber) {

        Account account = accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found"));

        return account.getBalance();
    }


    // ================================
// Update Account
// ================================
    public Account updateAccount(Long id, Account updatedAccount) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found with id: " + id
                        ));

        account.setStatus(updatedAccount.getStatus());
        account.setBalance(updatedAccount.getBalance());

        return accountRepository.save(account);
    }

    // ================================
// Delete Account
// ================================
    public void deleteAccount(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found with id: " + id
                        ));

        accountRepository.delete(account);
    }

    // ================================
// Get All Accounts
// ================================
    public List<Account> getAllAccounts() {

        return accountRepository.findAll();

    }

}
