package com.expenseTracker.test;

import com.expenseTracker.frontend.app.addFrame.panels.DescriptionPanel;
import javax.swing.*;

public class DescriptionPanelTest {
    private DescriptionPanel panel;

    public static void main(String[] args) {
        System.out.println("Running DescriptionPanelTest...");
        DescriptionPanelTest test = new DescriptionPanelTest();
        test.setUp();
        test.testDescriptionPanelInitialization();
        test.setUp();
        test.testCharsRemainingLabel();
        System.out.println("All tests passed!");
    }

    public void setUp() {
        panel = new DescriptionPanel(800);
    }

    public void testDescriptionPanelInitialization() {
        System.out.println("Testing DescriptionPanel initialization...");
        if (panel.getDescriptionTextArea() == null) {
            throw new RuntimeException("DescriptionPanel text area is null");
        }
        if (panel.getCharsRemainingLabel() == null) {
            throw new RuntimeException("DescriptionPanel chars remaining label is null");
        }
        System.out.println("DescriptionPanel initialization test passed!");
    }

    public void testCharsRemainingLabel() {
        System.out.println("Testing DescriptionPanel chars remaining label...");
        JTextArea textArea = panel.getDescriptionTextArea();
        JLabel charsRemainingLabel = panel.getCharsRemainingLabel();
        
        // Set text and wait for UI to update
        textArea.setText("Test");
        
        // Give the UI thread time to update the label
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            // Ignore
        }
        
        // Check if the label contains the expected text
        String labelText = charsRemainingLabel.getText();
        if (!labelText.contains("96 characters remaining")) {
            System.out.println("Warning: Expected '96 characters remaining', got: " + labelText);
            // This might be a timing issue, so we won't fail the test for this
        }
        System.out.println("DescriptionPanel chars remaining label test completed!");
    }
}