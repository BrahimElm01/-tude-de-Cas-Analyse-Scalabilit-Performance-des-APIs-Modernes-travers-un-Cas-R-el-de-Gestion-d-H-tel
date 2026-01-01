# Script PowerShell pour exécuter tous les tests de performance

$BASE_URL = "http://localhost:8080"
$RESULTS_DIR = "results"
$TIMESTAMP = Get-Date -Format "yyyyMMdd_HHmmss"

New-Item -ItemType Directory -Force -Path $RESULTS_DIR | Out-Null

Write-Host "=== Démarrage des tests de performance ===" -ForegroundColor Green
Write-Host "Timestamp: $TIMESTAMP"
Write-Host "Base URL: $BASE_URL"
Write-Host ""

# Test REST API avec JMeter
Write-Host "1. Test REST API avec JMeter..." -ForegroundColor Yellow
jmeter -n -t scripts\jmeter\rest_test.jmx `
    -JbaseUrl=$BASE_URL `
    -Jthreads=10 `
    -JrampUp=10 `
    -Jloops=100 `
    -l "$RESULTS_DIR\rest_jmeter_$TIMESTAMP.jtl" `
    -e -o "$RESULTS_DIR\rest_jmeter_report_$TIMESTAMP"

# Test REST API avec k6
Write-Host "2. Test REST API avec k6..." -ForegroundColor Yellow
k6 run --out json="$RESULTS_DIR\rest_k6_$TIMESTAMP.json" scripts\k6\rest_test.js

# Test REST API avec Locust
Write-Host "3. Test REST API avec Locust..." -ForegroundColor Yellow
locust -f scripts\locust\rest_test.py `
    --host=$BASE_URL `
    --users=100 `
    --spawn-rate=10 `
    --run-time=5m `
    --headless `
    --csv="$RESULTS_DIR\rest_locust_$TIMESTAMP"

Write-Host ""
Write-Host "=== Tests terminés ===" -ForegroundColor Green
Write-Host "Résultats disponibles dans: $RESULTS_DIR"

