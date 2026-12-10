@echo off
echo ========================================
echo   PHPTRAVELS Automation Test Suite
echo   Bug Slayers Team
echo ========================================
echo.

REM Check if Maven is installed
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo [ERROR] Maven is not installed or not in PATH!
    echo.
    echo Please install Maven from: https://maven.apache.org/download.cgi
    echo Or use an IDE like IntelliJ IDEA to run the tests.
    echo.
    pause
    exit /b 1
)

echo [INFO] Cleaning previous builds...
call mvn clean

echo.
echo [INFO] Installing dependencies...
call mvn install -DskipTests

echo.
echo [INFO] Running tests...
call mvn test

echo.
echo ========================================
echo   Test Execution Completed!
echo ========================================
pause
