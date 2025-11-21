#!/bin/bash

echo "======================================"
echo "  AI Assistant Bot - Launcher"
echo "======================================"
echo ""

# Check if compiled
if [ ! -d "bin" ]; then
    echo "Project not compiled. Running compilation..."
    ./compile.sh
    echo ""
fi

# Run the application
if [ "$1" == "--gui" ]; then
    echo "Starting AI Assistant Bot in GUI mode..."
    echo ""
    java -cp bin main.AIAssistant --gui
else
    echo "Starting AI Assistant Bot in Console mode..."
    echo ""
    java -cp bin main.AIAssistant
fi
