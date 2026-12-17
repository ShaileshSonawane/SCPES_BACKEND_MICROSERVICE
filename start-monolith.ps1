$ErrorActionPreference = "Stop"

$jdk21 = "C:\Users\Shailesh\.jdks\ms-21.0.12.1"
if (Test-Path $jdk21) {
    $env:JAVA_HOME = $jdk21
    $env:PATH = "$jdk21\bin;$env:PATH"
}

$jarPath = Join-Path $PSScriptRoot "scpes-monolith\target\scpes-monolith-1.0.0.jar"
if (-not (Test-Path $jarPath)) {
    Write-Host "Building scpes-monolith..." -ForegroundColor Cyan
    & .\mvnw.cmd -pl scpes-monolith -am package -DskipTests
}

Write-Host "Starting SCPES Monolith on http://localhost:8080 ..." -ForegroundColor Green
java -Xms128m -Xmx512m -jar $jarPath
