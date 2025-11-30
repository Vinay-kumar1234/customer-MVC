@echo off
REM Quick run script for Customer MVC Project
echo Starting Customer MVC Enterprise Application...
echo.

REM Set JAVA_HOME if not set
if "%JAVA_HOME%"=="" (
    echo JAVA_HOME not set. Attempting to set it...
    call setup-java-home.bat
    if errorlevel 1 (
        echo Failed to set JAVA_HOME. Please run setup-java-home.bat manually.
        pause
        exit /b 1
    )
)

REM Verify Java
java -version >nul 2>&1
if errorlevel 1 (
    echo Java not found. Please install Java JDK and set JAVA_HOME.
    pause
    exit /b 1
)

REM Run Maven
echo Building and running the application...
call mvn clean spring-boot:run

pause

