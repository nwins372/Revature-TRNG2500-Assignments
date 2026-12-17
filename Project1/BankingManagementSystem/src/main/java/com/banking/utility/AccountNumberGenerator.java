package com.banking.utility;

import java.security.SecureRandom;

public class AccountNumberGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final long MIN = 1_000_000_000L;   // 10-digit lower bound
    private static final long RANGE = 9_000_000_000L; // 1_000_000_000 .. 9_999_999_999

    /** Generates a random 10-digit account number in [1_000_000_000, 9_999_999_999]. */
    public static long generateAccountNumber() {
        return MIN + (long) (RANDOM.nextDouble() * RANGE);
    }
}