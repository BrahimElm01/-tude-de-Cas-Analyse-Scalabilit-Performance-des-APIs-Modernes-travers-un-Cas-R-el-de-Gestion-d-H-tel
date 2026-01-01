#!/bin/bash

# Script pour exécuter tous les tests de performance

BASE_URL="http://localhost:8080"
RESULTS_DIR="results"
TIMESTAMP=$(date +%Y%m%d_%H%M%S)

mkdir -p $RESULTS_DIR

echo "=== Démarrage des tests de performance ==="
echo "Timestamp: $TIMESTAMP"
echo "Base URL: $BASE_URL"
echo ""

# Test REST API
echo "1. Test REST API avec JMeter..."
jmeter -n -t scripts/jmeter/rest_test.jmx \
    -JbaseUrl=$BASE_URL \
    -Jthreads=10 \
    -JrampUp=10 \
    -Jloops=100 \
    -l $RESULTS_DIR/rest_jmeter_${TIMESTAMP}.jtl \
    -e -o $RESULTS_DIR/rest_jmeter_report_${TIMESTAMP}

echo "2. Test REST API avec k6..."
k6 run --out json=$RESULTS_DIR/rest_k6_${TIMESTAMP}.json scripts/k6/rest_test.js

echo "3. Test REST API avec Locust..."
locust -f scripts/locust/rest_test.py \
    --host=$BASE_URL \
    --users=100 \
    --spawn-rate=10 \
    --run-time=5m \
    --headless \
    --csv=$RESULTS_DIR/rest_locust_${TIMESTAMP}

echo ""
echo "=== Tests terminés ==="
echo "Résultats disponibles dans: $RESULTS_DIR"

