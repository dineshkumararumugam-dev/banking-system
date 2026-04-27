package com.bank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;


public class DepositRequest {
    @NotBlank(message = "Account number is required")
    private String accountNumber;

    @Positive(message = "Amount must be greater than zero")
    private double amount;

    // Getter
    public String getAccountNumber() {
        return accountNumber;
    }

    // Setter
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }


    // Getter
    public double getAmount() {
        return amount;
    }

    // Setter
    public void setAmount(double amount) {
        this.amount = amount;
    }


}
