#!/bin/bash

# Smart Parking System - Compile and Run Script
# macOS/Linux Bash Script

clear

echo ""
echo "╔══════════════════════════════════════╗"
echo "║  Smart Parking System - Java Demo    ║"
echo "╚══════════════════════════════════════╝"
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null
then
    echo "❌ ERROR: Java is not installed or not in PATH"
    echo "Please install Java JDK 8 or higher"
    exit 1
fi

echo "✓ Java found: $(java -version 2>&1 | head -n 1)"
echo ""

# Display menu
echo "Select an option:"
echo "1. Compile all Java files"
echo "2. Run the application"
echo "3. Compile and Run"
echo "4. Clean compiled files"
echo "5. Exit"
echo ""

read -p "Enter your choice (1-5): " choice

case $choice in
    1)
        compile
        ;;
    2)
        run
        ;;
    3)
        compile_and_run
        ;;
    4)
        clean
        ;;
    5)
        end
        ;;
    *)
        echo ""
        echo "❌ Invalid choice! Please enter 1-5"
        echo ""
        exit 1
        ;;
esac

compile() {
    echo ""
    echo "Compiling Java files..."
    echo ""
    
    javac -d . Main.java SystemLogger.java \
        com/parking/model/*.java \
        com/parking/strategy/*.java \
        com/parking/service/*.java
    
    if [ $? -eq 0 ]; then
        echo ""
        echo "✓ Compilation successful!"
        echo ""
    else
        echo ""
        echo "❌ Compilation failed!"
        exit 1
    fi
}

run() {
    echo ""
    echo "Running Smart Parking System..."
    echo ""
    
    java Main
    
    echo ""
    echo "✓ Application completed"
    echo ""
}

compile_and_run() {
    compile
    run
}

clean() {
    echo ""
    echo "Cleaning compiled files..."
    echo ""
    
    find com -name "*.class" -delete 2>/dev/null
    find . -maxdepth 1 -name "*.class" -delete 2>/dev/null
    
    echo "✓ Clean completed!"
    echo ""
}

end() {
    echo ""
    echo "Thank you for using Smart Parking System!"
    echo ""
    exit 0
}

# Execute the selected function if script reached here
$choice
