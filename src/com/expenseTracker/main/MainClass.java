package com.expenseTracker.main;

import com.expenseTracker.frontend.authentication.LoginFrame;

import javax.swing.*;

public class MainClass {
    public static void main(String[] args) {
        try {
            // Use system look and feel instead of FlatLaf to avoid dependency issues
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    new LoginFrame().setVisible(true);
                } catch (Exception e) {
                    System.err.println("Failed to start LoginFrame: " + e.getMessage());
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null, 
                        "Failed to start application. Please ensure:\n" +
                        "1. MySQL database is running\n" +
                        "2. Database is set up (run setup_database.sql)\n" +
                        "3. MySQL credentials are correct in config.properties\n\n" +
                        "Error: " + e.getMessage(), 
                        "Application Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}