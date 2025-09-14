@echo off
REM Creator Test Runner for Windows
REM This script runs only the creator registration tests

echo 🚀 Starting Creator Registration Test...
echo ========================================

REM Clean and compile
echo 📦 Cleaning and compiling project...
call mvn clean compile test-compile

if %errorlevel% neq 0 (
    echo ❌ Compilation failed!
    pause
    exit /b 1
)

echo ✅ Compilation successful!
echo.

REM Run creator test
echo 🧪 Running Creator Registration Test...
call mvn test -Dtest=CreatorTest

if %errorlevel% equ 0 (
    echo.
    echo 🎉 Creator test completed successfully!
    echo ========================================
) else (
    echo.
    echo ❌ Creator test failed!
    echo ========================================
    pause
    exit /b 1
)

echo.
echo 🏁 Test completed!
echo Check the test reports in target/surefire-reports/
pause
