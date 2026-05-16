@echo off
REM Smart Parking System - Compile and Run Script
REM Windows Batch File

setlocal enabledelayedexpansion

echo.
echo ╔══════════════════════════════════════╗
echo ║  Smart Parking System - Java Demo    ║
echo ╚══════════════════════════════════════╝
echo.

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo ❌ ERROR: Java is not installed or not in PATH
    echo Please install Java JDK 8 or higher
    pause
    exit /b 1
)

echo ✓ Java found
echo.

REM Display menu
echo Select an option:
echo 1. Compile all Java files
echo 2. Run the application
echo 3. Compile and Run
echo 4. Clean compiled files
echo 5. Exit
echo.

set /p choice="Enter your choice (1-5): "

if "%choice%"=="1" goto compile
if "%choice%"=="2" goto run
if "%choice%"=="3" goto compileandrun
if "%choice%"=="4" goto clean
if "%choice%"=="5" goto end
goto invalid

:compile
echo.
echo Compiling Java files...
echo.
javac -d . Main.java SystemLogger.java com\parking\model\*.java com\parking\strategy\*.java com\parking\service\*.java

if errorlevel 1 (
    echo ❌ Compilation failed!
    pause
    exit /b 1
)

echo.
echo ✓ Compilation successful!
echo.
pause
goto end

:run
echo.
echo Running Smart Parking System...
echo.
java Main

echo.
echo ✓ Application completed
echo.
pause
goto end

:compileandrun
echo.
echo Compiling Java files...
echo.
javac -d . Main.java SystemLogger.java com\parking\model\*.java com\parking\strategy\*.java com\parking\service\*.java

if errorlevel 1 (
    echo ❌ Compilation failed!
    pause
    exit /b 1
)

echo.
echo ✓ Compilation successful!
echo.
echo Running Smart Parking System...
echo.
java Main

echo.
echo ✓ Application completed
echo.
pause
goto end

:clean
echo.
echo Cleaning compiled files...
echo.

REM Remove class files from com\parking directories
for /d %%D in (com\*) do (
    echo Cleaning %%D...
    for /d %%SD in (%%D\*) do (
        del /q %%SD\*.class >nul 2>&1
    )
    del /q %%D\*.class >nul 2>&1
)

del /q *.class >nul 2>&1

echo.
echo ✓ Clean completed!
echo.
pause
goto end

:invalid
echo.
echo ❌ Invalid choice! Please enter 1-5
echo.
pause
goto compile

:end
echo.
echo Thank you for using Smart Parking System!
echo.
