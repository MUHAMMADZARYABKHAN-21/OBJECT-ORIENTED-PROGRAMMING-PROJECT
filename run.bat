@echo off
REM ==== FreelanceHub launcher (Windows) ====
REM Compiles all source files into the 'bin' folder, then runs the app.

cd /d "%~dp0"
if not exist bin mkdir bin

echo Compiling...
javac -d bin src\*.java
if errorlevel 1 (
    echo.
    echo Compilation failed. Make sure the JDK is installed and 'javac' is on your PATH.
    pause
    exit /b 1
)

echo Starting FreelanceHub...
cd bin
java Main
cd ..
pause
