@echo off
REM MongoDB Server Startup Script

echo ========================================
echo   Starting MongoDB Server
echo ========================================
echo.

REM Check if MongoDB exists
if not exist "C:\mongodb-7.0.5\bin\mongod.exe" (
    echo ERROR: MongoDB not found at C:\mongodb-7.0.5\bin\mongod.exe
    echo.
    echo Please download and extract MongoDB to C:\mongodb-7.0.5\
    echo Download: https://fastdl.mongodb.org/windows/mongodb-windows-x86_64-7.0.5.zip
    echo.
    pause
    exit /b 1
)

REM Create data directory if it doesn't exist
if not exist "C:\mongodb-data" (
    echo Creating C:\mongodb-data directory...
    mkdir C:\mongodb-data
)

echo Starting mongod.exe...
echo Keep this window open while using the application!
echo.
echo MongoDB will be available at: mongodb://localhost:27017
echo Press Ctrl+C to stop the server.
echo.

C:\mongodb-7.0.5\bin\mongod.exe --dbpath C:\mongodb-data --logpath C:\mongodb-logs\mongod.log --logappend
