@echo off
REM Quick Setup Script for BMI Console Application

echo ========================================
echo   BMI Console - Database Setup
echo ========================================
echo.
echo This script will initialize your MongoDB database.
echo.

REM Check if MongoDB is running
netstat -an | findstr ":27017" >nul
if errorlevel 1 (
    echo ERROR: MongoDB is not running!
    echo.
    echo Please start MongoDB in another terminal:
    echo   C:\mongodb-7.0.5\bin\mongod.exe --dbpath C:\mongodb-data
    echo.
    pause
    exit /b 1
)

echo ✓ MongoDB is running on port 27017
echo.

REM Compile if needed
if not exist "bin\db\DatabaseInitializer.class" (
    echo Compiling DatabaseInitializer...
    javac -d bin -cp "lib/*" src/db/DatabaseInitializer.java
    if errorlevel 1 (
        echo ERROR: Compilation failed!
        pause
        exit /b 1
    )
)

echo ✓ Running database initializer...
echo.
java -cp "bin;lib/*" db.DatabaseInitializer

if errorlevel 1 (
    echo.
    echo ERROR: Database initialization failed!
    pause
    exit /b 1
)

echo.
echo ========================================
echo   Setup Complete! ✓
echo ========================================
echo.
echo You can now run the BMI Application:
echo   java -cp "bin;lib/*" main.Main
echo.
pause
