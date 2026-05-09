# Quickstart: User Registration API

## Prerequisites

- Java 17 toolchain available to Gradle
- Project dependencies resolved through Gradle

## Run Tests

```bash
./gradlew test
```

Expected result: unit tests for service behavior and functional tests for the
HTTP registration workflow pass.

## Run Service

```bash
./gradlew bootRun
```

## Register a User

```bash
curl -i -X POST http://localhost:8080/api/v1/users \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Ana",
    "apellido": "Gomez",
    "direccion": "Calle 1",
    "telefono": "0999999999",
    "correo": "ana@example.com"
  }'
```

Expected result:

- HTTP status `201`
- JSON body includes `id`, `nombre`, `apellido`, `direccion`, `telefono`, and
  `correo`
- `id` is a UUID

## Missing Field Validation

```bash
curl -i -X POST http://localhost:8080/api/v1/users \
  -H "Content-Type: application/json" \
  -d '{
    "apellido": "Gomez",
    "direccion": "Calle 1",
    "telefono": "0999999999",
    "correo": "ana@example.com"
  }'
```

Expected result:

- HTTP status `400`
- JSON body identifies `nombre` as the missing field

## Duplicate Correo Validation

Run the successful registration request twice with the same `correo`.

Expected result for the second request:

- HTTP status `400`
- JSON body message indicates `usuario existente`

## Constitution Checks

- Endpoint remains versioned as `/api/v1/users`.
- Controllers exchange DTOs only.
- Business services do not contain routine operational logs.
- Duplicate correo and validation failures are mapped through centralized error
  handling.
