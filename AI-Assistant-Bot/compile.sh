#!/bin/bash

echo "======================================"
echo "  AI Assistant Bot - Compilation"
echo "======================================"
echo ""

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile all Java files
echo "Compiling Java files..."
find src -name "*.java" -print0 | xargs -0 javac -encoding UTF-8 -d bin -sourcepath src

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "To run the application:"
    echo "  Console mode: ./run.sh"
    echo "  GUI mode:     ./run.sh --gui"
else
    echo "✗ Compilation failed!"
    exit 1
fi
