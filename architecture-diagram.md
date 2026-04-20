# Architecture du Système Kafka

```mermaid
graph TB
    %% Infrastructure Docker
    subgraph "Docker Containers"
        ZK[Zookeeper<br/>Port: 2181]
        K[Kafka Broker<br/>Port: 9092]
    end
    
    %% Applications Spring Boot
    subgraph "Producer Service"
        PC[OrderController<br/>Port: 8081<br/>POST /api/orders]
        PS[OrderProducer Service]
        PM[Order Model]
    end
    
    subgraph "Consumer Service"
        CC[OrderController<br/>Port: 8082<br/>GET /api/orders/processed]
        CS[OrderConsumer Service]
        CM[Order Model]
    end
    
    %% Flux de données
    Client[Client HTTP] -->|1. POST Order| PC
    PC -->|2. Crée Order| PM
    PC -->|3. Envoie au Producer| PS
    PS -->|4. Publie sur topic "orders"| K
    K -->|5. Dépendance| ZK
    
    K -->|6. Consommation| CS
    CS -->|7. Traite Order| CM
    CS -->|8. Stocke en mémoire| CC
    Client -->|9. GET Processed Orders| CC
    
    %% Configuration
    subgraph "Configuration Files"
        PCONF[application-producer.yml<br/>- Port: 8081<br/>- Kafka: localhost:9092<br/>- JsonSerializer]
        CCONF[application-consumer.yml<br/>- Port: 8082<br/>- Kafka: localhost:9092<br/>- JsonDeserializer<br/>- Group: order-group]
        DCONF[docker-compose.yml<br/>- Zookeeper: 2181<br/>- Kafka: 9092]
    end
    
    %% Styles
    classDef docker fill:#e1f5fe
    classDef producer fill:#f3e5f5
    classDef consumer fill:#e8f5e8
    classDef config fill:#fff3e0
    
    class ZK,K docker
    class PC,PS,PM producer
    class CC,CS,CM consumer
    class PCONF,CCONF,DCONF config
```

## Explication de l'Architecture

### 1. Infrastructure Kafka (Docker)
- **Zookeeper** (Port 2181) : Service de coordination pour Kafka
- **Kafka Broker** (Port 9092) : Broker de messages qui gère les topics

### 2. Producer Service (Port 8081)
- **OrderController** : API REST qui reçoit les commandes via POST `/api/orders`
- **OrderProducer** : Service qui publie les commandes sur le topic Kafka "orders"
- **Order Model** : Objet commande avec id, produit, quantité, prix

### 3. Consumer Service (Port 8082)
- **OrderConsumer** : Service qui écoute le topic "orders" et traite les commandes
- **OrderController** : API REST qui expose les commandes traitées via GET `/api/orders/processed`
- **Order Model** : Même modèle de commande que le producer

### 4. Flux de Messages
1. Client envoie une commande HTTP au Producer
2. Producer génère un UUID et publie sur Kafka
3. Consumer reçoit le message via KafkaListener
4. Consumer traite la commande (simulation 1 seconde)
5. Consumer stocke l'ID en mémoire
6. Client peut consulter les commandes traitées

### 5. Configuration
- **Producer** : JsonSerializer, port 8081
- **Consumer** : JsonDeserializer, group-id "order-group", port 8082
- **Docker** : Infrastructure Kafka complète prête à l'emploi
