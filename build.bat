@echo off
REM ==================================================
REM Build script for java-cli-basics
REM ==================================================

REM Create bin directory if it doesn't exist
if not exist bin mkdir bin

REM Compile all .java files from src into bin
echo Compiling Java files...
javac -d bin src\App.java src\cli\ArgsParser.java src\commands\*.java

if %ERRORLEVEL% neq 0 (
    echo.
    echo Compilation FAILED.
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo Compilation SUCCESSFUL.
echo.

REM How to run instructions
echo To run the app, use:
echo java -cp bin src.App banner "Nasim Bayati"
echo java -cp bin src.App sum 1 2 3
echo java -cp bin src.App stats 5 2 9 2 4
pause
