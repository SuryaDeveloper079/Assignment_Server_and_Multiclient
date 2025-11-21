@echo off
echo ======================================
echo   AI Assistant Bot - Launcher
echo ======================================
echo.

REM Check if compiled
if not exist bin (
    echo Project not compiled. Running compilation...
    call compile.bat
    echo.
)

REM Run the application
if "%1"=="--gui" (
    echo Starting AI Assistant Bot in GUI mode...
    echo.
    java -cp bin main.AIAssistant --gui
) else (
    echo Starting AI Assistant Bot in Console mode...
    echo.
    java -cp bin main.AIAssistant
)

pause
