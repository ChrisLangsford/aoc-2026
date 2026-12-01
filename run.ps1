# Builds the application and opens the puzzle menu. Requires JDK 27.
$ErrorActionPreference = 'Stop'
Push-Location $PSScriptRoot
try {
    .\mvnw.cmd -q -B clean package -DskipTests
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
    java -jar target\advent-of-code-2026-0.0.1-SNAPSHOT.jar @args
}
finally {
    Pop-Location
}
