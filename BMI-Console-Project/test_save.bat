@echo off
REM Test BMI Application

cd /d "%~dp0"

REM Compile with correct classpath
echo Compiling Java files...
javac -d bin -cp "lib/*" src/db/MongoDBConnection.java src/model/BMIRecord.java src/service/BMIService.java src/main/Main.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Running application...
(
    echo 1
    echo TestUser
    echo 1.75
    echo 70
    echo 2
    echo 3
) | java -cp "bin;lib/*" main.Main

pause
