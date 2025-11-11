package com.expenseTracker.backend.db;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Utility class for password hashing and verification using BCrypt.
 */
public class PasswordUtils {
    /**
     * Hashes a password using BCrypt.
     * 
     * @param password the plain text password to hash
     * @return the hashed password
     */
    public static String hashPassword(String password)
    {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }

    /**
     * Checks if a plain text password matches a hashed password.
     * 
     * @param password the plain text password
     * @param hashedPassword the hashed password to compare against
     * @return true if the password matches, false otherwise
     */
    public static boolean checkIfPasswordMatches(String password, String hashedPassword)
    {
        return BCrypt.checkpw(password, hashedPassword);
    }
}