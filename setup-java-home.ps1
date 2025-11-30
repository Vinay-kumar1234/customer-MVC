# Setup JAVA_HOME for Customer MVC Project
# Run this script as Administrator for system-wide setting, or run normally for user-level setting

Write-Host "Setting up JAVA_HOME..." -ForegroundColor Green

# Find Java installation
$javaPath = (Get-Command java -ErrorAction SilentlyContinue).Path

if ($javaPath) {
    Write-Host "Found Java at: $javaPath" -ForegroundColor Yellow
    
    # Get the JDK directory (go up from bin/java.exe)
    if ($javaPath -match '\\bin\\java\.exe$') {
        $jdkPath = Split-Path (Split-Path $javaPath)
    } elseif ($javaPath -match 'javapath') {
        # For Oracle Java path links, try to find actual JDK
        $possiblePaths = @(
            "C:\Program Files\Java\jdk-24",
            "C:\Program Files\Java\jdk-21",
            "C:\Program Files\Java\jdk-17",
            "C:\Program Files\Java\jdk-11"
        )
        
        $jdkPath = $null
        foreach ($path in $possiblePaths) {
            if (Test-Path $path) {
                $jdkPath = $path
                break
            }
        }
        
        if (-not $jdkPath) {
            # Try to find any JDK
            $javaDirs = Get-ChildItem "C:\Program Files\Java" -Directory -ErrorAction SilentlyContinue | Where-Object { $_.Name -like "jdk*" }
            if ($javaDirs) {
                $jdkPath = $javaDirs[0].FullName
            }
        }
    } else {
        $jdkPath = Split-Path (Split-Path $javaPath)
    }
    
    if ($jdkPath -and (Test-Path "$jdkPath\bin\java.exe")) {
        Write-Host "Setting JAVA_HOME to: $jdkPath" -ForegroundColor Green
        
        # Set for current session
        $env:JAVA_HOME = $jdkPath
        $env:PATH = "$jdkPath\bin;$env:PATH"
        
        # Set for user (persistent)
        [System.Environment]::SetEnvironmentVariable("JAVA_HOME", $jdkPath, "User")
        
        Write-Host "JAVA_HOME has been set successfully!" -ForegroundColor Green
        Write-Host "Current JAVA_HOME: $env:JAVA_HOME" -ForegroundColor Cyan
        
        # Verify
        Write-Host "`nVerifying Java installation..." -ForegroundColor Yellow
        java -version
        
        Write-Host "`nYou may need to restart your terminal for changes to take effect system-wide." -ForegroundColor Yellow
    } else {
        Write-Host "Could not determine JDK path. Please set JAVA_HOME manually." -ForegroundColor Red
        Write-Host "JAVA_HOME should point to the JDK directory (e.g., C:\Program Files\Java\jdk-24)" -ForegroundColor Yellow
    }
} else {
    Write-Host "Java not found in PATH. Please install Java JDK first." -ForegroundColor Red
}

