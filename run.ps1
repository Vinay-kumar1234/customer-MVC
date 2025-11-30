# Quick run script for Customer MVC Project
Write-Host "Starting Customer MVC Enterprise Application..." -ForegroundColor Green
Write-Host ""

# Set JAVA_HOME if not set
if (-not $env:JAVA_HOME) {
    Write-Host "JAVA_HOME not set. Attempting to set it..." -ForegroundColor Yellow
    & .\setup-java-home.ps1
    if ($LASTEXITCODE -ne 0) {
        Write-Host "Failed to set JAVA_HOME. Please run setup-java-home.ps1 manually." -ForegroundColor Red
        exit 1
    }
}

# Verify Java
$javaCheck = Get-Command java -ErrorAction SilentlyContinue
if (-not $javaCheck) {
    Write-Host "Java not found. Please install Java JDK and set JAVA_HOME." -ForegroundColor Red
    exit 1
}

# Run Maven
Write-Host "Building and running the application..." -ForegroundColor Cyan
mvn clean spring-boot:run

