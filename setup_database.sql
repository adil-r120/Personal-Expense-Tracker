-- Create the database
CREATE DATABASE IF NOT EXISTS expense_tracker;

-- Create the user and grant privileges
CREATE USER IF NOT EXISTS 'expense_tracker_user'@'localhost' IDENTIFIED BY 'adil@321';
GRANT ALL PRIVILEGES ON expense_tracker.* TO 'expense_tracker_user'@'localhost';
FLUSH PRIVILEGES;

-- Use the database
USE expense_tracker;

-- Create user_data table
CREATE TABLE IF NOT EXISTS user_data (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    balance DECIMAL(10,2) DEFAULT 0.00
);

-- Create transactions table
CREATE TABLE IF NOT EXISTS transactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    type VARCHAR(10) NOT NULL,
    category VARCHAR(50) NOT NULL,
    date DATE NOT NULL,
    description TEXT,
    FOREIGN KEY (user_id) REFERENCES user_data(id)
); 