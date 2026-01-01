# Étude de Cas : Analyse de Scalabilité et Performance des APIs Modernes
## Cas Réel de Gestion d'Hôtel

## Contexte

Une plateforme de réservation d'hôtels souhaite implémenter une API qui permet de gérer les opérations suivantes :
- **Créer une réservation** : Les utilisateurs soumettent des informations sur le client, les dates de séjour, et les préférences de chambre.
- **Consulter une réservation** : L'API récupère les informations détaillées d'une réservation existante.
- **Modifier une réservation** : Les utilisateurs peuvent mettre à jour les dates ou les informations client.
- **Supprimer une réservation** : Une réservation peut être annulée par un utilisateur ou un administrateur.

Le système doit prendre en charge des millions de requêtes et être compatible avec des environnements multi-utilisateurs. Il doit également fonctionner efficacement pour des volumes de données variables (petits, moyens et grands messages).

## Objectifs de l'Étude

Comparer **REST**, **SOAP**, **GraphQL**, et **gRPC** dans un scénario réaliste en termes de :
1. **Performances** (latence, débit, consommation des ressources)
2. **Scalabilité** (capacité à gérer des charges croissantes)
3. **Simplicité d'implémentation**
4. **Sécurité et flexibilité**

Fournir des recommandations sur la technologie la plus adaptée à différents cas d'usage.

---

## Architecture

### Backend
- **REST** : Implémenté avec Spring Boot
- **SOAP** : Implémenté avec Spring Boot Web Services
- **GraphQL** : Implémenté avec GraphQL Java et Spring GraphQL
- **gRPC** : Implémenté avec la bibliothèque Java gRPC
- Hébergement sur un serveur local ou cloud avec des configurations identiques

### Base de Données
- **MySQL** pour stocker les données des réservations
- Les mêmes requêtes SQL sont utilisées pour garantir une équité dans la comparaison

### Frontend
- Un simple client en React.js pour tester les fonctionnalités CRUD (optionnel)

---

## Structure du Projet

```
hotel-reservation-api/
├── src/
│   ├── main/
│   │   ├── java/com/hotel/
│   │   │   ├── model/              # Entités JPA (Client, Chambre, Réservation)
│   │   │   ├── repository/         # Repositories Spring Data
│   │   │   ├── service/            # Services métier
│   │   │   ├── dto/                # Data Transfer Objects
│   │   │   ├── mapper/             # Mappers DTO <-> Entity
│   │   │   ├── controller/
│   │   │   │   ├── rest/           # Contrôleurs REST
│   │   │   │   ├── soap/           # Services SOAP
│   │   │   │   ├── graphql/        # Resolvers GraphQL
│   │   │   │   └── grpc/           # Services gRPC
│   │   │   ├── config/             # Configurations
│   │   │   └── HotelReservationApiApplication.java
│   │   ├── resources/
│   │   │   ├── application.yml
│   │   │   └── graphql/
│   │   │       └── schema.graphqls
│   │   └── proto/
│   │       └── reservation.proto
│   └── test/
├── scripts/
│   ├── jmeter/                     # Plans de test JMeter
│   ├── k6/                         # Scripts de test k6
│   ├── locust/                     # Scripts de test Locust
│   ├── generate_test_data.py       # Génération de données de test
│   ├── run_tests.sh                # Script d'exécution (Linux/Mac)
│   └── run_tests.ps1               # Script d'exécution (Windows)
├── monitoring/
│   ├── prometheus.yml
│   └── grafana/
├── docker-compose.yml
├── Dockerfile
└── pom.xml
```

---

## Modèles de Données

### Client
- `id` (Identifiant unique)
- `nom` (Nom du client)
- `prenom` (Prénom du client)
- `email` (Adresse e-mail)
- `telephone` (Numéro de téléphone)

### Chambre
- `id` (Identifiant unique)
- `type` (Type de chambre, par exemple : simple, double)
- `prix` (Prix par nuit)
- `disponible` (Statut de disponibilité)

### Réservation
- `id` (Identifiant unique)
- `client` (Référence au client associé)
- `chambre` (Référence à la chambre réservée)
- `dateDebut` (Date de début de séjour)
- `dateFin` (Date de fin de séjour)
- `preferences` (Préférences spécifiques pour la réservation)

---

## Endpoints des APIs

### REST API
- **Base URL** : `http://localhost:8080/api/rest/reservations`
- **POST** `/api/rest/reservations` - Créer une réservation
- **GET** `/api/rest/reservations/{id}` - Consulter une réservation
- **GET** `/api/rest/reservations` - Consulter toutes les réservations
- **PUT** `/api/rest/reservations/{id}` - Modifier une réservation
- **DELETE** `/api/rest/reservations/{id}` - Supprimer une réservation

### SOAP API
- **WSDL URL** : `http://localhost:8080/services/reservations?wsdl`
- **Endpoint** : `http://localhost:8080/services/reservations`

### GraphQL API
- **Endpoint** : `http://localhost:8080/graphql`
- **GraphiQL** : `http://localhost:8080/graphiql` (si activé)

### gRPC API
- **Port** : `9090`
- **Service** : `reservation.ReservationService`

---

## Installation et Démarrage

### Prérequis
- Java 17 ou supérieur
- Maven 3.6+
- Docker et Docker Compose (optionnel)
- MySQL 8.0+ (ou utiliser Docker)

### Installation Locale

1. **Cloner ou télécharger le projet**

2. **Configurer la base de données**
   - Créer une base de données MySQL nommée `hotel_db`
   - Modifier `src/main/resources/application.yml` si nécessaire

3. **Compiler le projet**
   ```bash
   mvn clean install
   ```

4. **Lancer l'application**
   ```bash
   mvn spring-boot:run
   ```

### Installation avec Docker

1. **Construire et lancer les services**
   ```bash
   docker-compose up -d
   ```

2. **Vérifier que les services sont démarrés**
   ```bash
   docker-compose ps
   ```

3. **Accéder aux services**
   - Application : http://localhost:8080
   - Prometheus : http://localhost:9091
   - Grafana : http://localhost:3000 (admin/admin)

---

## Scénarios de Test

### Opérations Testées
1. **Créer une réservation** (POST/Mutation/gRPC call)
2. **Consulter une réservation** (GET/Query/gRPC call)
3. **Modifier une réservation** (PUT/Mutation/gRPC call)
4. **Supprimer une réservation** (DELETE/Mutation/gRPC call)

### Variables de Test

#### Nombre de Requêtes Simultanées
- 10 requêtes
- 100 requêtes
- 500 requêtes
- 1000 requêtes

#### Taille des Messages
- **Petit** : 1 KB (réservation simple)
- **Moyen** : 10 KB (réservation avec détails supplémentaires)
- **Grand** : 100 KB (réservation complexe avec pièces jointes ou historique)

---

## Outils de Test et Monitoring

### Génération de Charge
- **Apache JMeter (v5.5)** : Outil open-source pour tester les performances et la charge des applications
- **k6 (v0.42.0)** : Outil moderne de test de charge basé sur JavaScript
- **Locust (v2.15.1)** : Framework de test de charge Python
- **Gatling (v3.9.0)** : Outil de test de charge haute performance basé sur Scala

### Monitoring et Analyse
- **Prometheus (v2.42.0)** : Système de surveillance et base de données temporelle
- **Grafana (v9.5.1)** : Plateforme d'analyse et de visualisation
- **Jaeger (v1.41.0)** : Système de traçage distribué
- **Elastic Stack (v8.7.0)** : Suite comprenant Elasticsearch, Logstash et Kibana

### Outils d'Analyse de Performance
- **Apache Benchmark (ab) (v2.3)** : Outil simple pour mesurer les performances des serveurs HTTP
- **wrk (v4.2.0)** : Outil de benchmarking HTTP moderne
- **Wireshark (v4.0.5)** : Analyseur de protocole réseau
- **Chrome DevTools** : Analyse des performances côté client

### Outils de Développement et Test
- **Postman (v10.13.0)** : Plateforme de collaboration pour le développement d'API
- **BloomRPC (v1.5.3)** : Client GUI pour tester les services gRPC
- **GraphQL Playground (v1.8.10)** : Interface interactive pour tester les requêtes GraphQL
- **SoapUI (v5.7.0)** : Outil de test pour les services SOAP et REST

---

## Protocole de Test

### Déploiement
- Chaque technologie est déployée sur un serveur avec des spécifications identiques (4 vCPU, 8 GB RAM, SSD 100 GB)
- Configuration d'un environnement Docker standardisé pour garantir la cohérence des tests
- Utilisation de Kubernetes pour orchestrer les déploiements à grande échelle

### Génération de Charge
- Utilisation de JMeter avec des plans de test paramétrables
- Configuration de k6 pour les tests de stress avec augmentation progressive
- Utilisation de Locust pour simuler des comportements utilisateurs réalistes
- Tests progressifs de 10 à 1000 requêtes simultanées avec paliers intermédiaires

### Collecte des Données
- Configuration de Prometheus pour collecter des métriques à intervalles de 15 secondes
- Création de tableaux de bord Grafana personnalisés
- Utilisation de Jaeger pour tracer le parcours complet des requêtes
- Exportation des logs vers Elasticsearch pour une analyse approfondie
- Utilisation de scripts d'extraction de données pour générer des rapports CSV

### Réplicabilité
- Chaque test est répété trois fois pour garantir la cohérence des résultats
- Utilisation de scripts d'automatisation pour standardiser les procédures
- Documentation détaillée de chaque configuration de test
- Mise en place d'un pipeline CI/CD pour automatiser l'exécution des tests

---

## Exécution des Tests

### Préparation

1. **Générer les données de test**
   ```bash
   python scripts/generate_test_data.py
   ```

2. **Démarrer l'application et les services de monitoring**
   ```bash
   docker-compose up -d
   ```

### Exécution avec JMeter

```bash
jmeter -n -t scripts/jmeter/rest_test.jmx \
    -JbaseUrl=http://localhost:8080 \
    -Jthreads=100 \
    -JrampUp=10 \
    -Jloops=1000 \
    -l results/rest_jmeter.jtl \
    -e -o results/rest_jmeter_report
```

### Exécution avec k6

```bash
k6 run --out json=results/rest_k6.json scripts/k6/rest_test.js
```

### Exécution avec Locust

```bash
locust -f scripts/locust/rest_test.py \
    --host=http://localhost:8080 \
    --users=100 \
    --spawn-rate=10 \
    --run-time=5m \
    --headless \
    --csv=results/rest_locust
```

### Exécution de tous les tests (Linux/Mac)

```bash
chmod +x scripts/run_tests.sh
./scripts/run_tests.sh
```

### Exécution de tous les tests (Windows)

```powershell
.\scripts\run_tests.ps1
```

---

## Métriques d'Évaluation

### Performances
- **Latence** : Temps moyen de réponse pour chaque opération
- **Débit (Throughput)** : Nombre de requêtes traitées par seconde

### Consommation des Ressources
- **CPU** : Utilisation du processeur en pourcentage
- **Mémoire** : Utilisation de la mémoire en MB

### Simplicité d'Implémentation
- **Temps nécessaire** : Temps de développement en heures
- **Nombre de lignes de code** : Complexité du code
- **Disponibilité des outils** : Facilité d'utilisation des outils
- **Courbe d'apprentissage** : Temps nécessaire pour maîtriser la technologie

### Sécurité
- **Support TLS/SSL** : Chiffrement des communications
- **Gestion de l'authentification** : Support OAuth2, JWT, etc.
- **Résistance aux attaques** : Protection contre les vulnérabilités courantes

---

## Résultats des Tests

### Performances : Temps de Réponse (Latence)

#### Taille du Message : 1 KB

| Opération | REST (ms) | SOAP (ms) | GraphQL (ms) | gRPC (ms) |
|-----------|-----------|-----------|--------------|-----------|
| Créer     |           |           |              |           |
| Consulter |           |           |              |           |
| Modifier  |           |           |              |           |
| Supprimer |           |           |              |           |

#### Taille du Message : 10 KB

| Opération | REST (ms) | SOAP (ms) | GraphQL (ms) | gRPC (ms) |
|-----------|-----------|-----------|--------------|-----------|
| Créer     |           |           |              |           |
| Consulter |           |           |              |           |
| Modifier  |           |           |              |           |
| Supprimer |           |           |              |           |

#### Taille du Message : 100 KB

| Opération | REST (ms) | SOAP (ms) | GraphQL (ms) | gRPC (ms) |
|-----------|-----------|-----------|--------------|-----------|
| Créer     |           |           |              |           |
| Consulter |           |           |              |           |
| Modifier  |           |           |              |           |
| Supprimer |           |           |              |           |

### Performances : Débit (Throughput)

| Nombre de Requêtes Simultanées | REST (req/s) | SOAP (req/s) | GraphQL (req/s) | gRPC (req/s) |
|--------------------------------|--------------|--------------|-----------------|--------------|
| 10                             |              |              |                 |              |
| 100                            |              |              |                 |              |
| 500                            |              |              |                 |              |
| 1000                           |              |              |                 |              |

### Consommation des Ressources

#### CPU

| Requêtes Simultanées | CPU REST (%) | CPU SOAP (%) | CPU GraphQL (%) | CPU gRPC (%) |
|----------------------|--------------|--------------|-----------------|--------------|
| 10                   |              |              |                 |              |
| 100                  |              |              |                 |              |
| 500                  |              |              |                 |              |
| 1000                 |              |              |                 |              |

#### Mémoire

| Requêtes Simultanées | Mémoire REST (MB) | Mémoire SOAP (MB) | Mémoire GraphQL (MB) | Mémoire gRPC (MB) |
|----------------------|-------------------|-------------------|----------------------|-------------------|
| 10                   |                   |                   |                      |                   |
| 100                  |                   |                   |                      |                   |
| 500                  |                   |                   |                      |                   |
| 1000                 |                   |                   |                      |                   |

### Simplicité d'Implémentation

| Critère | REST | SOAP | GraphQL | gRPC |
|---------|------|------|---------|------|
| Temps d'implémentation (heures) | | | | |
| Nombre de lignes de code | | | | |
| Disponibilité des outils | | | | |
| Courbe d'apprentissage (jours) | | | | |

### Sécurité

| Critère | REST | SOAP | GraphQL | gRPC |
|---------|------|------|---------|------|
| Support TLS/SSL | Oui/Non | Oui/Non | Oui/Non | Oui/Non |
| Gestion de l'authentification | | | | |
| Résistance aux attaques | | | | |

### Résumé Global

| Critère | REST | SOAP | GraphQL | gRPC |
|---------|------|------|---------|------|
| Latence Moyenne (ms) | | | | |
| Débit Moyen (req/s) | | | | |
| Utilisation CPU Moyenne (%) | | | | |
| Utilisation Mémoire Moyenne (MB) | | | | |
| Sécurité | | | | |
| Simplicité d'Implémentation | | | | |

---

## Analyse et Recommandations

### Analyse des Résultats

*[À compléter après l'exécution des tests]*

### Recommandations par Cas d'Usage

#### REST
- **Avantages** : 
- **Inconvénients** : 
- **Cas d'usage recommandés** : 

#### SOAP
- **Avantages** : 
- **Inconvénients** : 
- **Cas d'usage recommandés** : 

#### GraphQL
- **Avantages** : 
- **Inconvénients** : 
- **Cas d'usage recommandés** : 

#### gRPC
- **Avantages** : 
- **Inconvénients** : 
- **Cas d'usage recommandés** : 

---

## Conclusion

*[À compléter après l'analyse complète des résultats]*

---

## Références

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [GraphQL Documentation](https://graphql.org/)
- [gRPC Documentation](https://grpc.io/)
- [SOAP Specification](https://www.w3.org/TR/soap/)
- [REST Architectural Style](https://restfulapi.net/)
- [JMeter Documentation](https://jmeter.apache.org/)
- [k6 Documentation](https://k6.io/docs/)
- [Locust Documentation](https://docs.locust.io/)

---

## Auteur

Étude réalisée dans le cadre du cours d'Architecture des Composants d'Entreprise.

---

## Licence

Ce projet est fourni à des fins éducatives.

