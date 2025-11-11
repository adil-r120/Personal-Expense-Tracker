# Change to the project directory
Set-Location "c:\Users\mdadi\Downloads\expense-tracker-java-main (1)\expense-tracker-java-main"

# Set the classpath
$CLASSPATH = "lib/other/*;lib/apache-poi/*;src"

# Compile the main class
Write-Host "Compiling the application..."
javac -cp $CLASSPATH src/com/expenseTracker/main/MainClass.java

# Check if compilation was successful
if ($LASTEXITCODE -eq 0) {
    Write-Host "Compilation successful."
    Write-Host ""
    Write-Host "IMPORTANT: Before running the application, you need to set up the database."
    Write-Host "Run the following command manually and provide your MySQL root password:"
    Write-Host "   mysql -u root -p < setup_database.sql"
    Write-Host ""
    Write-Host "The database setup will create:"
    Write-Host " - Database: expense_tracker"
    Write-Host " - User: expense_tracker_user"
    Write-Host " - Password: adil@321"
    Write-Host ""
    Write-Host "Attempting to run the application now (it may fail if database is not set up)..."
    Write-Host ""
    
    # Run the main class
    java -cp $CLASSPATH com.expenseTracker.main.MainClass
} else {
    Write-Host "Compilation failed."
}