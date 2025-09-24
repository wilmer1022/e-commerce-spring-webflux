# Backend with Java and Kafka

This is a simple backend designed to demonstrate how to use Java and Kafka to build a simple messaging system.

## Prerequisites

- Java 17 or higher
- Gradle

## Microservices

The project is divided into:

- `auth-ms`: a simple authentication microservice
- `product-ms`: a simple product microservice
- `shopping-cart-ms`: a simple shopping cart microservice
- `notification-service`: a simple notification serverless service

## Running the project

To run the project, you can use the following commands:

```bash
# Build the project
./gradlew build

# Run the auth-ms
./gradlew :auth-ms:bootRun
```

## Testing the project

To test the project, you can use the following commands:

```bash
# Run the tests
./gradlew test
```