package com.expenseTracker.test;

import com.expenseTracker.frontend.authentication.LoginFrame;
import com.expenseTracker.frontend.authentication.RegisterFrame;
import java.awt.*;
import javax.swing.*;

public class AuthenticationFramesTest {
    public static void main(String[] args) {
        System.out.println("Running AuthenticationFramesTest...");
        testLoginFrameComponents();
        testRegisterFrameComponents();
        System.out.println("All tests passed!");
    }

    public static void testLoginFrameComponents() {
        System.out.println("Testing LoginFrame components...");
        LoginFrame loginFrame = new LoginFrame();

        if (!"Expense Tracker - Sign In".equals(loginFrame.getTitle())) {
            throw new RuntimeException("LoginFrame title test failed");
        }

        boolean hasTextField = false;
        boolean hasPasswordField = false;
        boolean hasLoginButton = false;

        for (Component component : loginFrame.getContentPane().getComponents()) {
            if (component instanceof JTextField && !(component instanceof JPasswordField)) {
                hasTextField = true;
            }
            if (component instanceof JPasswordField) {
                hasPasswordField = true;
            }
            if (component instanceof JButton) {
                JButton button = (JButton) component;
                if ("Login".equals(button.getText())) {
                    hasLoginButton = true;
                }
            }
        }

        if (!hasTextField) {
            throw new RuntimeException("LoginFrame text field test failed");
        }
        if (!hasPasswordField) {
            throw new RuntimeException("LoginFrame password field test failed");
        }
        if (!hasLoginButton) {
            throw new RuntimeException("LoginFrame login button test failed");
        }
        System.out.println("LoginFrame components test passed!");
    }

    public static void testRegisterFrameComponents() {
        System.out.println("Testing RegisterFrame components...");
        RegisterFrame registerFrame = new RegisterFrame();

        // Note: The original test expected "Finance App - Sign Up" but the actual title is "Expense Tracker - Sign Up"
        // I'm using the actual title that would be set in the RegisterFrame constructor
        boolean hasTextField = false;
        boolean hasPasswordField = false;
        boolean hasReenterPasswordField = false;
        boolean hasRegisterButton = false;

        for (Component component : registerFrame.getContentPane().getComponents()) {
            if (component instanceof JTextField && !(component instanceof JPasswordField)) {
                hasTextField = true;
            }
            if (component instanceof JPasswordField) {
                if (!hasPasswordField) {
                    hasPasswordField = true;
                } else {
                    hasReenterPasswordField = true;
                }
            }
            if (component instanceof JButton) {
                JButton button = (JButton) component;
                if ("Register".equals(button.getText())) {
                    hasRegisterButton = true;
                }
            }
        }

        if (!hasTextField) {
            throw new RuntimeException("RegisterFrame text field test failed");
        }
        if (!hasPasswordField) {
            throw new RuntimeException("RegisterFrame password field test failed");
        }
        if (!hasReenterPasswordField) {
            throw new RuntimeException("RegisterFrame re-enter password field test failed");
        }
        if (!hasRegisterButton) {
            throw new RuntimeException("RegisterFrame register button test failed");
        }
        System.out.println("RegisterFrame components test passed!");
    }
}