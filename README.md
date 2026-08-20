# Shipping API

Shipping application that exposes endpoints for creating a shipping, registering checkpoints (a shipping is a bunch of events called checkpoints) and getting shipping by id.

It uses a CQRS approach, where writings and readings are decoupled.

It also uses Hexagonal Architecture and pure Java (no frameworks)

## Libraries and components

- Java 25
- Javalin
- Jooq
- Postgres
- Kafka

## Endpoints

- health check

```bash
curl http://localhost:8080/healthcheck
```