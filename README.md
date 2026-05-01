# Distributed Fraud Detection System

## 🚀 Overview

A **distributed, event-driven fraud detection system** built using Java, Spring Boot, Kafka, and Redis.

The system processes high-throughput transaction streams in real time, detects fraudulent patterns using **stateful analysis**, and generates alerts asynchronously.

---

## 🧱 High-level Architecture

```text
Transaction Service → Kafka (transactions topic)
        ↓
Fraud Detection Service
        ↓
Redis (state store)
        ↓
Kafka (fraud-alerts topic)
        ↓
Alert Service
```

---

## 🔥 Key Features

### 1. Event-Driven Architecture

* Built on Apache Kafka for asynchronous communication
* Decouples producers and consumers for scalability

---

### 2. Stateful Fraud Detection

* Uses Redis to maintain user transaction history
* Enables **sliding-window analysis**

---

### 3. Fraud Detection Rules

#### 🔹 High Frequency Transactions

* Detects multiple transactions within a short time window

#### 🔹 Location Anomaly

* Flags transactions from different locations in quick succession

---

### 4. Fault Tolerance

* Retry mechanism for transient failures
* Dead Letter Queue (DLQ) for failed events

---

### 5. TTL-Based Data Management

* Redis keys expire automatically
* Prevents stale data and memory growth

---

## 🧠 Core Concepts Used

* Microservices Architecture
* Event-Driven Systems
* Distributed Systems
* Stateful Processing
* Fault Tolerance (Retry + DLQ)

---

## ⚙️ Tech Stack

* **Java 21**
* **Spring Boot**
* **Apache Kafka**
* **Redis**
* **Maven**

---

## ▶️ How to Run

### 1. Start Kafka

```bash
docker-compose up -d
```

---

### 2. Start Redis

```bash
docker run -d -p 6379:6379 redis
```

---

### 3. Run Services

* transaction-service → port 8081
* fraud-detection-service → port 8082
* alert-service → port 8083

```bash
mvn spring-boot:run
```

---

## 📬 Sample API

### Create Transaction

**POST /transactions**

```json
{
  "transactionId": "txn1",
  "userId": "user1",
  "amount": 5000,
  "location": "Pune"
}
```

---

## 🔄 Flow

1. Transaction is published to Kafka
2. Fraud Detection Service consumes event
3. Fetches user state from Redis
4. Applies fraud rules
5. If fraud detected → publish alert
6. Alert Service processes notification

---

## 📈 Future Improvements

* Deploy on AWS (MSK, ElastiCache, ECS)
* Add advanced fraud detection rules
* Integrate monitoring (Prometheus/Grafana)
* Add dashboard for fraud analytics

---

## 👨‍💻 Author

@crasharoo(Ashutosh K)
