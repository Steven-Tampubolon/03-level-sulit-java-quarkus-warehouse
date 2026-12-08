# Warehouse API

A Quarkus service for tracking warehouse stock.

## Requirements
- JDK 21
- Maven 3.9+
- PostgreSQL 15+

## Setup
Create a PostgreSQL database named `warehouse` and provide credentials through environment variables.

```bash
export DB_USERNAME=warehouse
export DB_PASSWORD=warehouse
export DB_JDBC_URL=jdbc:postgresql://localhost:5432/warehouse
./mvnw quarkus:dev
```

The service listens on port 8080. Health information is available under `/q/health`.
