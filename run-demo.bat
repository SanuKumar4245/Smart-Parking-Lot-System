@echo off
echo.
echo ================================================================
echo   SMART PARKING LOT SYSTEM - AUTOMATED DEMO
echo ================================================================
echo.
echo Compiling...
cd src
javac Demo.java model\*.java service\*.java strategy\*.java observer\*.java factory\*.java ui\*.java repository\*.java util\*.java config\*.java 2>nul

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo Starting automated demo...
    echo.
    java Demo
) else (
    echo Compilation failed! Please check for errors.
    pause
)

