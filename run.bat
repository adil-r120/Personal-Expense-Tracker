@echo off
set CLASSPATH=lib\other\*;lib\apache-poi\*;src
javac -cp %CLASSPATH% src\com\expenseTracker\main\MainClass.java
java -cp %CLASSPATH% com.expenseTracker.main.MainClass
pause 