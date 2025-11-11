@echo off
echo Setting up the database...
mysql -u root -p < setup_database.sql
echo Database setup complete!
pause 