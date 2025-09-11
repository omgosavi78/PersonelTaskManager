@echo off
echo Starting Personal Task Manager Backend...
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Error: Java is not installed or not in PATH
    echo Please install Java 17 or higher
    pause
    exit /b 1
)

REM Check if Maven is installed
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Error: Maven is not installed or not in PATH
    echo Please install Maven 3.6 or higher
    pause
    exit /b 1
)

echo Java and Maven are available
echo.

REM Check if MySQL is running (optional)
echo Checking MySQL connection...
mysql --version >nul 2>&1
if %errorlevel% neq 0 (
    echo Warning: MySQL command not found. Please ensure MySQL is running.
) else (
    echo MySQL is available
)

echo.
echo Building the project...
call mvn clean install -DskipTests

if %errorlevel% neq 0 (
    echo Error: Build failed
    pause
    exit /b 1
)

echo.
echo Build successful! Starting the application...
echo.
echo The application will start on http://localhost:8080
echo Press Ctrl+C to stop the application
echo.

call mvn spring-boot:run

pause
