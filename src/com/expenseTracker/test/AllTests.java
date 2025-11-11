package com.expenseTracker.test;

public class AllTests {
    public static void main(String[] args) {
        System.out.println("Running all tests...");
        
        try {
            System.out.println("\n=== Running UserTest ===");
            UserTest.main(new String[0]);
            
            System.out.println("\n=== Running AuthenticationFramesTest ===");
            AuthenticationFramesTest.main(new String[0]);
            
            System.out.println("\n=== Running AmountPanelTest ===");
            AmountPanelTest.main(new String[0]);
            
            System.out.println("\n=== Running CategoryPanelTest ===");
            CategoryPanelTest.main(new String[0]);
            
            System.out.println("\n=== Running DescriptionPanelTest ===");
            DescriptionPanelTest.main(new String[0]);
            
            System.out.println("\n=== Running PlaceholderTextFieldTest ===");
            PlaceholderTextFieldTest.main(new String[0]);
            
            System.out.println("\n=== Running TransactionTypePanelTest ===");
            TransactionTypePanelTest.main(new String[0]);
            
            System.out.println("\n=== All tests completed successfully! ===");
        } catch (Exception e) {
            System.err.println("Test failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}