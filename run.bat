@echo off
echo.
echo ================================================================
echo   SMART PARKING LOT SYSTEM - STANDARD INTERACTIVE UI
echo ================================================================
echo.
echo Compiling...
cd src
javac Main.java model\*.java service\*.java strategy\*.java observer\*.java factory\*.java ui\*.java repository\*.java util\*.java config\*.java 2>nul

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo Starting interactive UI (empty parking lot)...
    echo.
    java Main
) else (
    echo Compilation failed! Please check for errors.
    pause
)

