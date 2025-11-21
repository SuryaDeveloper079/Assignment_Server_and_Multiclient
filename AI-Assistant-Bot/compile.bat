@echo off
echo ======================================
echo   AI Assistant Bot - Compilation
echo ======================================
echo.

REM Create bin directory if it doesn't exist
if not exist bin mkdir bin

REM Compile all Java files
echo Compiling Java files...
dir /s /B src\*.java > sources.txt
javac -d bin -sourcepath src @sources.txt
del sources.txt

if %ERRORLEVEL% EQU 0 (
    echo [SUCCESS] Compilation successful!
    echo.
    echo To run the application:
    echo   Console mode: run.bat
    echo   GUI mode:     run.bat --gui
) else (
    echo [ERROR] Compilation failed!
    pause
    exit /b 1
)

pause
