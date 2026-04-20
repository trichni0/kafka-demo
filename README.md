# POC Microservices Java/Spring Boot avec Kafka

Ce projet démontre une communication simple entre deux microservices utilisant Apache Kafka.

## Architecture

- **Producer Service** (port 8081): Envoie des commandes vers Kafka
- **Consumer Service** (port 8083): Reçoit et traite les commandes depuis Kafka
- **Kafka**: Broker de messages (port 9092)

## Prérequis

- Java 11+
- Maven 3.6+
- Docker et Docker Compose

## Démarrage

### 1. Démarrer Kafka
```bash
docker-compose up -d
```

### 2. Démarrer le Producer Service
```bash
mvn spring-boot:run -Pproducer
```

### 3. Démarrer le Consumer Service
```bash
mvn spring-boot:run -Pconsumer
```

## Test de l'application

### Créer une commande (Producer)
```bash
curl -X POST http://localhost:8081/api/orders \
  -H "Content-Type: application/json" \
  -d '{"product":"Laptop","quantity":1,"price":999.99}'
  
 
```
## Windows PowerShell
Invoke-RestMethod -Uri http://localhost:8081/api/orders/test -Method GET

### Test rapide
```bash
curl http://localhost:8081/api/orders/test
```

### Vérifier le statut du consumer
```bash
curl http://localhost:8083/api/orders/status
```

## Windows PowerShell
Invoke-RestMethod -Uri http://localhost:8083/api/orders/status -Method GET

### Voir les commandes traitées
```bash
curl http://localhost:8083/api/orders/processed
```

## Windows PowerShell
Invoke-RestMethod -Uri http://localhost:8083/api/orders/processed -Method GET


## Structure du projet

```
src/main/java/org/example/
  producer/
    controller/OrderController.java
    model/Order.java
    service/OrderProducer.java
    ProducerApplication.java
  consumer/
    controller/OrderController.java
    model/Order.java
    service/OrderConsumer.java
    ConsumerApplication.java
```

## Configuration

- `application-producer.yml`: Configuration du service producteur
- `application-consumer.yml`: Configuration du service consommateur
- `docker-compose.yml`: Configuration Kafka et Zookeeper

## Arrêter l'application

```bash
docker-compose down
```

## Logs

Les logs montrent les messages envoyés et reçus via Kafka, démontrant la communication asynchrone entre les services.
