#!/usr/bin/env bash
# ==== FreelanceHub launcher (Mac / Linux) ====
# Compiles all source files into the 'bin' folder, then runs the app.

cd "$(dirname "$0")" || exit 1
mkdir -p bin

echo "Compiling..."
if ! javac -d bin src/*.java; then
    echo
    echo "Compilation failed. Make sure the JDK is installed and 'javac' is on your PATH."
    exit 1
fi

echo "Starting FreelanceHub..."
cd bin && java Main
