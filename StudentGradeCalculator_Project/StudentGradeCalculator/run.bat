@echo off
REM Compile and run the Student Grade Calculator
cd /d "%~dp0"
if not exist out mkdir out
javac -d out src\StudentGradeCalculator.java
if errorlevel 1 exit /b 1
java -cp out StudentGradeCalculator
pause
