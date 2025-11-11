# Run the expense tracker application with error handling

# Change to the project directory
Set-Location "c:\Users\mdadi\Downloads\expense-tracker-java-main (1)\expense-tracker-java-main"

# Set the classpath
$CLASSPATH = "lib/other/*;lib/apache-poi/*;src"

Write-Host "Starting Expense Tracker Application..."
Write-Host "====================================="
Write-Host ""

# Run the main class with error output
try {
    java -cp $CLASSPATH com.expenseTracker.main.MainClass
} catch {
    Write-Host "Error running application: $_"
}

Write-Host ""
Write-Host "Application finished."