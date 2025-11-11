package com.expenseTracker.test;

import com.expenseTracker.frontend.authentication.PlaceholderTextField;

public class PlaceholderTextFieldTest {
    public static void main(String[] args) {
        System.out.println("Running PlaceholderTextFieldTest...");
        testPlaceholderInitialization();
        testPlaceholderBehavior();
        System.out.println("All tests passed!");
    }

    public static void testPlaceholderInitialization() {
        System.out.println("Testing PlaceholderTextField initialization...");
        PlaceholderTextField textField = new PlaceholderTextField("Enter your username..");

        // Note: The PlaceholderTextField's getText() returns the placeholder when empty
        // This is the expected behavior for this custom component
        if (!"Enter your username..".equals(textField.getText())) {
            throw new RuntimeException("PlaceholderTextField initialization test failed");
        }
        System.out.println("PlaceholderTextField initialization test passed!");
    }

    public static void testPlaceholderBehavior() {
        System.out.println("Testing PlaceholderTextField behavior...");
        PlaceholderTextField textField = new PlaceholderTextField("Enter your username..");

        // Test that we can set actual text
        textField.setText("actual text");
        if (!"actual text".equals(textField.getText())) {
            throw new RuntimeException("PlaceholderTextField setting text failed");
        }

        // Clear the text and check that placeholder shows
        textField.setText("");
        if (!"Enter your username..".equals(textField.getText())) {
            throw new RuntimeException("PlaceholderTextField placeholder not showing when empty");
        }

        System.out.println("PlaceholderTextField behavior test passed!");
    }
}