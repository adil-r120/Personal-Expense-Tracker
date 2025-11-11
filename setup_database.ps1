# Setup database for expense tracker application

# Path to MySQL executable
$mysqlPath = "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe"

# Check if MySQL exists
if (-not (Test-Path $mysqlPath)) {
    Write-Host "MySQL executable not found at $mysqlPath"
    exit 1
}

Write-Host "Setting up the expense tracker database..."

# Try without password first (common default for local installations)
Write-Host "Attempting to create database without password..."
& $mysqlPath -u root -e "CREATE DATABASE IF NOT EXISTS expense_tracker;" 2>$null

if ($LASTEXITCODE -ne 0) {
    Write-Host "Failed without password. Please manually run setup_database.sql with your MySQL root credentials."
    Write-Host "Example: mysql -u root -p < setup_database.sql"
    exit 1
}

# Continue with the rest of the setup since no password worked
Write-Host "Creating user..."
& $mysqlPath -u root -e "CREATE USER IF NOT EXISTS 'expense_tracker_user'@'localhost' IDENTIFIED BY 'adil@321';"

Write-Host "Granting privileges..."
& $mysqlPath -u root -e "GRANT ALL PRIVILEGES ON expense_tracker.* TO 'expense_tracker_user'@'localhost';"

Write-Host "Flushing privileges..."
& $mysqlPath -u root -e "FLUSH PRIVILEGES;"

Write-Host "Creating user_data table..."
& $mysqlPath -u root -e "CREATE TABLE IF NOT EXISTS expense_tracker.user_data (id INT AUTO_INCREMENT PRIMARY KEY, username VARCHAR(50) UNIQUE NOT NULL, password VARCHAR(255) NOT NULL, balance DECIMAL(10,2) DEFAULT 0.00);"

Write-Host "Creating transactions table..."
& $mysqlPath -u root -e "CREATE TABLE IF NOT EXISTS expense_tracker.transactions (id INT AUTO_INCREMENT PRIMARY KEY, user_id INT NOT NULL, amount DECIMAL(10,2) NOT NULL, type VARCHAR(10) NOT NULL, category VARCHAR(50) NOT NULL, date DATE NOT NULL, description TEXT, FOREIGN KEY (user_id) REFERENCES user_data(id));"

Write-Host "Database setup complete!"