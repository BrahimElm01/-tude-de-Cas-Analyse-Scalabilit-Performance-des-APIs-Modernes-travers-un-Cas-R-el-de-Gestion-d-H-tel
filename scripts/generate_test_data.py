#!/usr/bin/env python3
"""
Script pour générer des données de test de différentes tailles
pour tester les APIs avec des messages de 1KB, 10KB et 100KB
"""

import json
import random
import string

def generate_random_string(length):
    """Génère une chaîne aléatoire de la longueur spécifiée"""
    return ''.join(random.choices(string.ascii_letters + string.digits, k=length))

def create_reservation_payload(size_kb):
    """Crée un payload de réservation de la taille spécifiée en KB"""
    base_payload = {
        "clientId": random.randint(1, 100),
        "chambreId": random.randint(1, 50),
        "dateDebut": "2024-01-01",
        "dateFin": "2024-01-05",
        "preferences": ""
    }
    
    # Taille approximative du payload de base (environ 100 bytes)
    base_size = len(json.dumps(base_payload))
    target_size = size_kb * 1024  # Convertir en bytes
    
    # Générer des préférences pour atteindre la taille cible
    preferences_size = target_size - base_size - 50  # Marge de sécurité
    if preferences_size > 0:
        base_payload["preferences"] = generate_random_string(preferences_size)
    
    return base_payload

def main():
    sizes = [1, 10, 100]  # KB
    
    for size in sizes:
        payload = create_reservation_payload(size)
        filename = f"test_data_{size}kb.json"
        
        with open(filename, 'w', encoding='utf-8') as f:
            json.dump(payload, f, indent=2)
        
        actual_size = len(json.dumps(payload))
        print(f"Generated {filename}: {actual_size} bytes ({actual_size/1024:.2f} KB)")

if __name__ == "__main__":
    main()

