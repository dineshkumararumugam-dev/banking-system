package com.bank.controller;

import com.bank.model.Account;
import com.bank.service.AccountService;
import com.bank.dto.DepositRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/account")

public class AccountController {

    @Autowired
    private AccountService accountService;

    // ================================
    // Create Account
    // ================================
    @PostMapping("/create")

    public Account createAccount(@RequestBody Account account) {

        return accountService.createAccount(account);

    }

    // ================================
    // Deposit Money
    // ================================
    @PostMapping("/deposit")

    public Account depositMoney(
            @RequestBody DepositRequest request) {

        return accountService.deposit(
                request.getAccountNumber(),
                request.getAmount()
        );

    }


    // ================================
    // Withdraw Money
    // ================================
    @PostMapping("/withdraw")

    public Account withdrawMoney(
            @RequestBody DepositRequest request) {

        return accountService.withdraw(
                request.getAccountNumber(),
                request.getAmount()
        );

    }

    // ================================
    // Check Balance
    // ================================
    @GetMapping("/balance/{accountNumber}")

    public double checkBalance(
            @PathVariable String accountNumber) {

        return accountService.checkBalance(accountNumber);

    }

    // ================================
// Update Account
// ================================
    @PutMapping("/update/{id}")
    public Account updateAccount(
            @PathVariable Long id,
            @RequestBody Account account) {

        return accountService.updateAccount(id, account);
    }

    // ================================
// Delete Account
// ================================
    @DeleteMapping("/delete/{id}")
    public String deleteAccount(@PathVariable Long id) {

        accountService.deleteAccount(id);

        return "Account deleted successfully";
    }

    // ================================
// Get All Accounts
// ================================
    @GetMapping("/all")
    public List<Account> getAllAccounts() {

        return accountService.getAllAccounts();

    }

}
