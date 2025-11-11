package com.expenseTracker.test;

import com.expenseTracker.backend.data.User;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class UserTest {
    public static void main(String[] args) {
        System.out.println("Running UserTest...");
        testUserInitialization();
        testBalanceUpdate();
        System.out.println("All tests passed!");
    }

    public static void testUserInitialization() {
        System.out.println("Testing user initialization...");
        User user = new User(1, "testUser", "password123", new BigDecimal("100.00"));

        if (user.getId() != 1) {
            throw new RuntimeException("User ID test failed");
        }
        if (!"testUser".equals(user.getUsername())) {
            throw new RuntimeException("Username test failed");
        }
        if (!"password123".equals(user.getPassword())) {
            throw new RuntimeException("Password test failed");
        }
        if (!new BigDecimal("100.00").setScale(2, RoundingMode.FLOOR).equals(user.getBalance())) {
            throw new RuntimeException("Balance test failed");
        }
        System.out.println("User initialization test passed!");
    }

    public static void testBalanceUpdate() {
        System.out.println("Testing balance update...");
        User user = new User(1, "testUser", "password123", new BigDecimal("100.00"));

        user.setBalance(new BigDecimal("200.987"));

        if (!new BigDecimal("200.98").setScale(2, RoundingMode.FLOOR).equals(user.getBalance())) {
            throw new RuntimeException("Balance update test failed");
        }
        System.out.println("Balance update test passed!");
    }
}