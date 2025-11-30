@echo off
REM Setup JAVA_HOME for Customer MVC Project
echo Setting up JAVA_HOME...

REM Try to find Java installation
where java >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo Java not found in PATH. Please install Java JDK first.
    pause
    exit /b 1
)

REM Common Java installation paths
set "JAVA_HOME=C:\Program Files\Java\jdk-24"
if not exist "%JAVA_HOME%\bin\java.exe" (
    set "JAVA_HOME=C:\Program Files\Java\jdk-21"
)
if not exist "%JAVA_HOME%\bin\java.exe" (
    set "JAVA_HOME=C:\Program Files\Java\jdk-17"
)
if not exist "%JAVA_HOME%\bin\java.exe" (
    set "JAVA_HOME=C:\Program Files\Java\jdk-11"
)

if exist "%JAVA_HOME%\bin\java.exe" (
    echo Found Java at: %JAVA_HOME%
    
    REM Set for current session
    set JAVA_HOME=%JAVA_HOME%
    set PATH=%JAVA_HOME%\bin;%PATH%
    
    REM Set for user (persistent)
    setx JAVA_HOME "%JAVA_HOME%" >nul 2>&1
    setx PATH "%JAVA_HOME%\bin;%PATH%" >nul 2>&1
    
    echo JAVA_HOME has been set to: %JAVA_HOME%
    echo.
    echo Verifying Java installation...
    java -version
    echo.
    echo You may need to restart your terminal for changes to take effect.
) else (
    echo Could not find Java JDK installation.
    echo Please set JAVA_HOME manually to your JDK directory.
    echo Example: setx JAVA_HOME "C:\Program Files\Java\jdk-24"
)

pause

