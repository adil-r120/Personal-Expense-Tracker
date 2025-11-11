package com.expenseTracker.test;

import com.expenseTracker.frontend.app.addFrame.panels.CategoryPanel;

public class CategoryPanelTest {
    private CategoryPanel panel;

    public static void main(String[] args) {
        System.out.println("Running CategoryPanelTest...");
        CategoryPanelTest test = new CategoryPanelTest();
        test.setUp();
        test.testCategoryPanelInitialization();
        test.setUp();
        test.testUpdateCategories();
        System.out.println("All tests passed!");
    }

    public void setUp() {
        panel = new CategoryPanel(800, true);
    }

    public void testCategoryPanelInitialization() {
        System.out.println("Testing CategoryPanel initialization...");
        if (panel.getCategoryComboBox() == null) {
            throw new RuntimeException("CategoryPanel combo box is null");
        }
        // Number of expense categories should be 12
        if (panel.getCategoryComboBox().getItemCount() != 12) {
            throw new RuntimeException("CategoryPanel should have 12 expense categories, but has " + panel.getCategoryComboBox().getItemCount());
        }
        System.out.println("CategoryPanel initialization test passed!");
    }

    public void testUpdateCategories() {
        System.out.println("Testing CategoryPanel update categories...");
        panel.updateCategories(false); // Update for income
        // Number of income categories should be 6
        if (panel.getCategoryComboBox().getItemCount() != 6) {
            throw new RuntimeException("CategoryPanel should have 6 income categories, but has " + panel.getCategoryComboBox().getItemCount());
        }
        System.out.println("CategoryPanel update categories test passed!");
    }
}