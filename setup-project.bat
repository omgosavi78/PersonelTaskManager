@echo off
echo ========================================
echo Personal Task Manager - Project Setup
echo ========================================
echo.

REM Check prerequisites
echo Checking prerequisites...

REM Check Java
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Java is not installed or not in PATH
    echo Please install Java 17 or higher
    pause
    exit /b 1
) else (
    echo [OK] Java is available
)

REM Check Maven
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Maven is not installed or not in PATH
    echo Please install Maven 3.6 or higher
    pause
    exit /b 1
) else (
    echo [OK] Maven is available
)

REM Check Node.js
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Node.js is not installed or not in PATH
    echo Please install Node.js 16 or higher
    pause
    exit /b 1
) else (
    echo [OK] Node.js is available
)

REM Check npm
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] npm is not installed or not in PATH
    echo Please install npm
    pause
    exit /b 1
) else (
    echo [OK] npm is available
)

REM Check MySQL
mysql --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [WARNING] MySQL command not found
    echo Please ensure MySQL 8.0+ is installed and running
) else (
    echo [OK] MySQL is available
)

echo.
echo ========================================
echo Setting up Backend
echo ========================================

cd backend

REM Install backend dependencies
echo Installing backend dependencies...
call mvn clean install -DskipTests

if %errorlevel% neq 0 (
    echo [ERROR] Backend build failed
    pause
    exit /b 1
)

echo [OK] Backend dependencies installed successfully

REM Setup database
echo.
echo Setting up database...
echo Please ensure MySQL is running and enter your MySQL root password when prompted

mysql -u root -p < database-setup.sql

if %errorlevel% neq 0 (
    echo [WARNING] Database setup may have failed
    echo Please manually run database-setup.sql
) else (
    echo [OK] Database setup completed
)

cd ..

echo.
echo ========================================
echo Setting up Frontend
echo ========================================

REM Install frontend dependencies
echo Installing frontend dependencies...
call npm install

if %errorlevel% neq 0 (
    echo [ERROR] Frontend dependencies installation failed
    pause
    exit /b 1
)

echo [OK] Frontend dependencies installed successfully

echo.
echo ========================================
echo Setup Complete!
echo ========================================
echo.
echo To start the application:
echo.
echo 1. Start the backend:
echo    cd backend
echo    run-backend.bat
echo.
echo 2. Start the frontend (in a new terminal):
echo    npm run dev
echo.
echo 3. Open your browser and go to:
echo    http://localhost:5173
echo.
echo 4. For API testing, import the Postman collection:
echo    backend/Personal-Task-Manager-API.postman_collection.json
echo.
echo Default test user credentials:
echo    Email: john@example.com
echo    Password: password123
echo.
echo ========================================

pause
