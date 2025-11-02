# Spring Boot Kafka Consumer Example

This project is a simple Spring Boot application that demonstrates how to configure and use Spring Kafka to consume messages from a Kafka topic.

The application listens to a specified Kafka topic, automatically deserializes incoming JSON messages into a `Customer` Java object, and logs the consumed data. It specifically demonstrates how to configure a robust `JsonDeserializer` wrapped in an `ErrorHandlingDeserializer` to prevent a poison pill (a malformed message) from stopping the entire consumer.

This project is intended to be run alongside the **kafka-producer-example** project.

## Tech Stack & Tools

* **Java 21**
* **Spring Boot 3.5.7** (using `spring-boot-starter-web` and `spring-kafka`)
* **Apache Kafka**
* **Apache Zookeeper**
* **Docker & Docker Compose**
* **Apache Maven**
* **Lombok**

## Prerequisites

Before you begin, ensure you have the following tools installed on your system:
* **Java 21** (or newer)
* **Apache Maven**
* **Docker** and **Docker Compose**
* An IDE (like **IntelliJ IDEA** or VS Code)
* A tool to make HTTP requests (like `curl` or Postman)

## Setup & Run Guide

Follow these steps to get the Kafka environment and the applications running.

### 1. Start Kafka Environment

The project includes a `docker-compose.yml` file to easily start a Zookeeper and Kafka instance locally.

1.  Open a terminal and navigate to the root of *either* project directory (consumer or producer).
2.  Run the following command to start the containers in detached mode:

    ```bash
    docker compose up -d
    ```

This command will:
* Start a **Zookeeper** container on port `2181`.
* Start a **Kafka** broker on port `9092`.

### 2. Run the Spring Boot Applications

You will need to run both the **producer** and **consumer** applications.

* **Run the Consumer (this project)**:
    * From your IDE: Locate `KafkaConsumerExampleApplication.java` and run its `main` method.
    * From the command line: `./mvnw spring-boot:run`
    * The consumer application will start on port **`9292`**.

* **Run the Producer (kafka-producer-example project)**:
    * Open the `kafka-producer-example` project in a separate IDE window or terminal.
    * From your IDE: Locate `KafkaProducerExampleApplication.java` and run its `main` method.
    * From the command line: `./mvnw spring-boot:run`
    * The producer application will start on port **`9191`**.

Both applications will connect to the Kafka broker at `localhost:9092`.

### 3. Test the Consumer

Once both applications are running, you can send a `Customer` JSON message by calling the **producer's** REST endpoint.

* **Using `curl`**:
  Open a new terminal and run the following `curl` command to send a POST request to the producer's API:

    ```bash
    curl -X POST http://localhost:9191/producer-app/publish \
    -H "Content-Type: application/json" \
    -d '{"id":101,"name":"Test Customer","email":"test@example.com","contactNo":"555-1234"}'
    ```

* **What it does**:
    1.  This request hits the `EventController` in the **producer** application.
    2.  The producer serializes the `Customer` object into JSON and publishes it to the `kafka-serialization-demo` topic.
    3.  The **consumer** application, which is listening to that same topic, receives the message.

* **Expected Output**:
  In your **consumer application's** console logs, you will immediately see the output from the `KafkaMessageListener`, confirming the message was consumed and deserialized:

    ```
    INFO --- [ntainer#0-0-C-1] c.e.k.c.consumer.KafkaMessageListener  : consumer consume the events Customer(id=101, name=Test Customer, email=test@example.com, contactNo=555-1234)
    ```
  (You will also see a confirmation message in the producer's console log).

## How Configuration Works

### 1. `application.yml`
The application's configuration is externalized in `src/main/resources/application.yaml`. This file defines the server port and the specific Kafka topic and group ID for the listener.

```yaml
spring:
  application:
    name: kafka-consumer-example

kafka:
  topic: kafka-serialization-demo
  group-id: order-group

server:
  port: 9292
```

