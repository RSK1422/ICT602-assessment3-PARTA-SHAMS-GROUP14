@echo off
echo ===========================================
echo    SHAMS Healthcare - JUnit Test Runner
echo ===========================================
echo.

echo Step 1: Creating output directories...
mkdir target\test-classes 2>nul
mkdir target\surefire-reports 2>nul

echo.
echo Step 2: Compiling main source code...
javac -cp "src/main/java" -d target/test-classes src/main/java/com/shams/domain/model/*.java src/main/java/com/shams/repository/*.java src/main/java/com/shams/service/*.java src/main/java/com/shams/Application.java

if %errorlevel% neq 0 (
    echo ❌ Main compilation failed!
    pause
    exit /b 1
)

echo.
echo Step 3: Compiling test code...
javac -cp "src/main/java;lib/junit-jupiter-api-5.9.2.jar;lib/junit-platform-console-standalone-1.9.2.jar" -d target/test-classes src/test/java/com/shams/service/*.java

if %errorlevel% neq 0 (
    echo ❌ Test compilation failed!
    pause
    exit /b 1
)

echo.
echo Step 4: Running JUnit tests...
java -jar lib/junit-platform-console-standalone-1.9.2.jar --class-path "target/test-classes;src/main/java" --scan-classpath --details=tree

echo.
echo Step 5: Tests completed!
echo.

echo ===========================================
pause