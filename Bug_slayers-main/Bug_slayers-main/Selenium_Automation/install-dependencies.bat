@echo off
echo ========================================
echo   Installing Project Dependencies
echo   Bug Slayers Team
echo ========================================
echo.

REM Check if Maven is installed
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo [ERROR] Maven is not installed or not in PATH!
    echo.
    echo Please install Maven from: https://maven.apache.org/download.cgi
    echo.
    echo Installation Steps:
    echo 1. Download Maven from the official website
    echo 2. Extract it to C:\Program Files\Apache\Maven
    echo 3. Add Maven bin directory to System PATH
    echo 4. Restart command prompt and run this script again
    echo.
    pause
    exit /b 1
)

echo [INFO] Maven found! Version:
call mvn --version
echo.

echo [INFO] Cleaning project...
call mvn clean

echo.
echo [INFO] Downloading and installing all dependencies...
call mvn install -DskipTests

echo.
if %errorlevel% equ 0 (
    echo ========================================
    echo   Dependencies installed successfully!
    echo ========================================
    echo.
    echo You can now run tests using:
    echo   - run-tests.bat (normal mode)
    echo   - run-tests-headless.bat (headless mode)
    echo   - Or run directly from your IDE
) else (
    echo ========================================
    echo   Installation failed!
    echo ========================================
    echo Please check the error messages above.
)

echo.
pause
