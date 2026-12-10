@echo off
echo ========================================
echo   PHPTRAVELS Automation Test Suite
echo   Running in HEADLESS mode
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

REM Backup current config
copy /Y src\test\resources\config.properties src\test\resources\config.properties.backup >nul

REM Enable headless mode
powershell -Command "(Get-Content src\test\resources\config.properties) -replace 'headless=false', 'headless=true' | Set-Content src\test\resources\config.properties"

echo [INFO] Cleaning previous builds...
call mvn clean

echo.
echo [INFO] Installing dependencies...
call mvn install -DskipTests

echo.
echo [INFO] Running tests in headless mode...
call mvn test

REM Restore original config
copy /Y src\test\resources\config.properties.backup src\test\resources\config.properties >nul
del src\test\resources\config.properties.backup >nul

echo.
echo ========================================
echo   Test Execution Completed!
echo ========================================
pause
