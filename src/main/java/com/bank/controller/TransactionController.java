package com.bank.controller;

import com.bank.model.Transaction;
import com.bank.service.TransactionService;
import com.bank.dto.TransferRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transaction")

public class TransactionController {

    @Autowired
    private TransactionService transactionService;



    // ================================
    // Transfer Money
    // ================================
    @PostMapping("/transfer")

    public Transaction transferMoney(
            @RequestBody TransferRequest request) {

        return transactionService.transferMoney(
                request.getFromAccount(),
                request.getToAccount(),
                request.getAmount()
        );

    }

    // ================================
    // Transaction History
    // ================================
    @GetMapping("/history/{accountNumber}")

    public List<Transaction> getTransactionHistory(
            @PathVariable String accountNumber) {

        return transactionService.getTransactionHistory(accountNumber);

    }

    // ================================
// Delete Transaction
// ================================
    @DeleteMapping("/delete/{id}")
    public String deleteTransaction(
            @PathVariable Long id) {

        transactionService.deleteTransaction(id);

        return "Transaction deleted successfully";
    }

}
