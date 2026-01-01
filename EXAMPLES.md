# Exemples de Requêtes pour Tester les APIs

## REST API

### Créer une réservation
```bash
curl -X POST http://localhost:8080/api/rest/reservations \
  -H "Content-Type: application/json" \
  -d '{
    "clientId": 1,
    "chambreId": 1,
    "dateDebut": "2024-01-01",
    "dateFin": "2024-01-05",
    "preferences": "Chambre avec vue sur mer"
  }'
```

### Consulter une réservation
```bash
curl -X GET http://localhost:8080/api/rest/reservations/1
```

### Consulter toutes les réservations
```bash
curl -X GET http://localhost:8080/api/rest/reservations
```

### Modifier une réservation
```bash
curl -X PUT http://localhost:8080/api/rest/reservations/1 \
  -H "Content-Type: application/json" \
  -d '{
    "clientId": 1,
    "chambreId": 1,
    "dateDebut": "2024-01-02",
    "dateFin": "2024-01-06",
    "preferences": "Chambre avec vue sur mer, étage supérieur"
  }'
```

### Supprimer une réservation
```bash
curl -X DELETE http://localhost:8080/api/rest/reservations/1
```

---

## GraphQL API

### Créer une réservation
```graphql
mutation {
  createReservation(input: {
    clientId: 1
    chambreId: 1
    dateDebut: "2024-01-01"
    dateFin: "2024-01-05"
    preferences: "Chambre avec vue sur mer"
  }) {
    id
    clientNom
    clientPrenom
    chambreType
    dateDebut
    dateFin
  }
}
```

### Consulter une réservation
```graphql
query {
  reservation(id: 1) {
    id
    clientNom
    clientPrenom
    clientEmail
    chambreType
    dateDebut
    dateFin
    preferences
  }
}
```

### Consulter toutes les réservations
```graphql
query {
  reservations {
    id
    clientNom
    chambreType
    dateDebut
    dateFin
  }
}
```

### Modifier une réservation
```graphql
mutation {
  updateReservation(id: 1, input: {
    clientId: 1
    chambreId: 1
    dateDebut: "2024-01-02"
    dateFin: "2024-01-06"
    preferences: "Chambre avec vue sur mer, étage supérieur"
  }) {
    id
    dateDebut
    dateFin
    preferences
  }
}
```

### Supprimer une réservation
```graphql
mutation {
  deleteReservation(id: 1)
}
```

**Accès GraphiQL** : http://localhost:8080/graphiql

---

## SOAP API

### WSDL
Accéder au WSDL : http://localhost:8080/services/reservations?wsdl

### Exemple de requête SOAP (avec SoapUI ou Postman)

**Créer une réservation** :
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:createReservation xmlns:ns2="http://hotel.com/soap">
         <clientId>1</clientId>
         <chambreId>1</chambreId>
         <dateDebut>2024-01-01</dateDebut>
         <dateFin>2024-01-05</dateFin>
         <preferences>Chambre avec vue sur mer</preferences>
      </ns2:createReservation>
   </soap:Body>
</soap:Envelope>
```

**Consulter une réservation** :
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:getReservation xmlns:ns2="http://hotel.com/soap">
         <id>1</id>
      </ns2:getReservation>
   </soap:Body>
</soap:Envelope>
```

---

## gRPC API

### Utilisation avec BloomRPC ou grpcurl

**Créer une réservation** :
```bash
grpcurl -plaintext -d '{
  "client_id": 1,
  "chambre_id": 1,
  "date_debut": "2024-01-01",
  "date_fin": "2024-01-05",
  "preferences": "Chambre avec vue sur mer"
}' localhost:9090 reservation.ReservationService/CreateReservation
```

**Consulter une réservation** :
```bash
grpcurl -plaintext -d '{"id": 1}' localhost:9090 reservation.ReservationService/GetReservation
```

**Consulter toutes les réservations** :
```bash
grpcurl -plaintext localhost:9090 reservation.ReservationService/GetAllReservations
```

**Modifier une réservation** :
```bash
grpcurl -plaintext -d '{
  "id": 1,
  "client_id": 1,
  "chambre_id": 1,
  "date_debut": "2024-01-02",
  "date_fin": "2024-01-06",
  "preferences": "Chambre avec vue sur mer, étage supérieur"
}' localhost:9090 reservation.ReservationService/UpdateReservation
```

**Supprimer une réservation** :
```bash
grpcurl -plaintext -d '{"id": 1}' localhost:9090 reservation.ReservationService/DeleteReservation
```

---

## Tests avec Postman

### Collection Postman
1. Importer la collection depuis le fichier `postman_collection.json` (à créer)
2. Configurer la variable d'environnement `baseUrl` = `http://localhost:8080`
3. Exécuter les requêtes

---

## Tests avec JMeter

1. Ouvrir JMeter
2. Charger le plan de test : `scripts/jmeter/rest_test.jmx`
3. Configurer les variables :
   - `baseUrl` = `http://localhost:8080`
   - `threads` = 10, 100, 500, 1000
   - `rampUp` = 10
   - `loops` = 100
4. Exécuter le test
5. Consulter les résultats dans le rapport HTML généré

---

## Tests avec k6

```bash
k6 run scripts/k6/rest_test.js
```

Pour spécifier une URL différente :
```bash
BASE_URL=http://localhost:8080 k6 run scripts/k6/rest_test.js
```

---

## Tests avec Locust

1. Démarrer Locust :
```bash
locust -f scripts/locust/rest_test.py --host=http://localhost:8080
```

2. Ouvrir http://localhost:8089 dans le navigateur
3. Configurer le nombre d'utilisateurs et le taux de spawn
4. Démarrer le test

Pour un test en mode headless :
```bash
locust -f scripts/locust/rest_test.py \
  --host=http://localhost:8080 \
  --users=100 \
  --spawn-rate=10 \
  --run-time=5m \
  --headless \
  --csv=results/locust_test
```

