 Midas Core - Spring Boot Implementation

This project is a Spring Boot conversion of the [Forage Midas Kafka-based system](https://github.com/vagabond-systems/forage-midas). It uses Kafka for transaction messaging, H2 database for temporary storage, and exposes RESTful APIs for interaction.

---

 Features

- Kafka-based transaction producer and consumer
- REST API to post new transactions
- In-memory H2 database integration
- Kafka logs for real-time consumption tracking
- Postman + H2 Console support for easy testing

---

  Technologies Used

- Java 17
- Spring Boot 3.2.5
- Spring Kafka 3.1.4
- Spring Web
- Spring Data JPA
- H2 Database
- Postman (for API testing)
- Kafka (locally running)
- Testcontainers (for Kafka integration testing)

---

 Project Structure

com.midas.core
├── controller # REST APIs
├── model # Entity classes
├── repository # Spring Data JPA
├── service # Service interfaces
├── service.impl # Service implementations
├── kafka # Kafka producer & consumer
└── MidasCoreApplication.java



---

Requirements

- Java 17+
- Apache Kafka running on `localhost:9092`
- Maven
- Postman (or any REST client)

---

 ▶ How to Run

### 1. Clone the repository


git clone https://github.com/your-username/midas-core-springboot.git
cd midas-core-springboot
2. Start Kafka 

# Start Zookeeper
bin/zookeeper-server-start.sh config/zookeeper.properties

# Start Kafka broker
bin/kafka-server-start.sh config/server.properties
3. Run the Spring Boot application
./mvnw spring-boot:run
App will run on: http://localhost:8080

REST API - Postman Testing
 POST Transaction
URL: http://localhost:8080/api/transactions

Method: POST

Headers:

Content-Type: application/json

Body (JSON):


{
  "transactionId": 1,
  "amount": 5000,
  "timestamp": "2025-08-06T12:30:00"
}
If successful, it will return: Transaction created successfully

 H2 Console - Check Stored Data
URL to Access:
http://localhost:8080/h2-console
JDBC Settings:
JDBC URL: jdbc:h2:mem:midasdb

Username: sa

Password: (leave blank)

Once logged in, run:

SELECT * FROM transactions;
 Kafka Topic Info
Kafka Topic: transactions

Messages are published by Spring Kafka producer.

Consumer listens and logs the transactions.

Consumed Transaction:
Transaction{id=1, amount=5000, timestamp=2025-08-06T12:30:00}
