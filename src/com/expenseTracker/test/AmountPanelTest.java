package com.expenseTracker.test;

import com.expenseTracker.frontend.app.addFrame.panels.AmountPanel;

public class AmountPanelTest {
    private AmountPanel panel;

    public static void main(String[] args) {
        System.out.println("Running AmountPanelTest...");
        AmountPanelTest test = new AmountPanelTest();
        test.setUp();
        test.testAmountPanelInitialization();
        test.setUp();
        test.testClearMethod();
        System.out.println("All tests passed!");
    }

    public void setUp() {
        panel = new AmountPanel(800);
    }

    public void testAmountPanelInitialization() {
        System.out.println("Testing AmountPanel initialization...");
        if (panel.getAmountEnteringTextField() == null) {
            throw new RuntimeException("AmountPanel text field is null");
        }
        if (!"".equals(panel.getAmountEnteringTextField().getText())) {
            throw new RuntimeException("AmountPanel text field should be empty initially");
        }
        System.out.println("AmountPanel initialization test passed!");
    }

    public void testClearMethod() {
        System.out.println("Testing AmountPanel clear method...");
        panel.getAmountEnteringTextField().setText("100");
        panel.clear();
        if (!"".equals(panel.getAmountEnteringTextField().getText())) {
            throw new RuntimeException("AmountPanel clear method failed");
        }
        System.out.println("AmountPanel clear method test passed!");
    }
}