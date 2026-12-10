package com.banking.utility;

import java.util.Random;

public class AccountNumberGenerator {
    private static final Random random = new Random();

    // For generating account numbers
    // Random number between 1 billion and 9 billion
    public static long generateAccountNumber() {
        return 1_000_000_000L + (long)(random.nextDouble() * 9_000_000_000L);
    }
    
    public static long generateCustomerNumber() {
    	return -1L;
    }
}