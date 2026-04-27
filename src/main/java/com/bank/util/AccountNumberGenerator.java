package com.bank.util;

import java.util.Random;

public class AccountNumberGenerator {

    private static final Random random = new Random();

    public static String generateAccountNumber() {

        // Generate 6-digit account number
        int number = 100000 + random.nextInt(900000);

        return String.valueOf(number);
    }

}
