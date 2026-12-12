# Space Mission Simulator

A **step-by-step** space mission simulator built with Java 21 and Spring Boot 3.5.
The user drives each mission one step at a time from a "Mission Control" console:
fueling, liftoff, stage separation and orbit. Every step can fail.

The project also includes a **warehouse** (fuel and parts) and a **launch queue** (a single
launch pad), to practice transactions, queues and concurrency.

## Mission states

```mermaid
stateDiagram-v2
    [*] --> PLANNED
    PLANNED --> FUELING
    FUELING --> LIFTOFF
    LIFTOFF --> STAGE_SEPARATION
    STAGE_SEPARATION --> ORBIT
    ORBIT --> COMPLETED
    COMPLETED --> [*]

    PLANNED --> FAILED
    FUELING --> FAILED
    LIFTOFF --> FAILED
    STAGE_SEPARATION --> FAILED
    ORBIT --> FAILED
    FAILED --> [*]
```

`COMPLETED` and `FAILED` are final states: a mission cannot leave them.

## Tech stack

| Area        | Tools                                                        |
|-------------|--------------------------------------------------------------|
| Language    | Java 21                                                      |
| Framework   | Spring Boot 3.5 (Web, Validation, Data JPA, Actuator)        |
| Database    | PostgreSQL 16 (Docker) · H2 for tests                        |
| Tests       | JUnit 5, Mockito, AssertJ, Testcontainers                    |
| API docs    | springdoc-openapi (Swagger UI)                               |
| Quality     | Spotless (Google Java Format), Checkstyle, JaCoCo            |
| CI          | GitHub Actions                                               |

## Requirements

- **JDK 21**. `JAVA_HOME` must point to it before running `mvnw`.
- Docker (Rancher Desktop) for the local database.
- Maven is **not** required: use the Maven Wrapper (`./mvnw`, or `.\mvnw` in PowerShell).

## Run the app

```bash
docker compose up -d      # start PostgreSQL on localhost:5433
./mvnw spring-boot:run    # start the app with the dev profile (default)
```

Then open:

- Swagger UI: <http://localhost:8080/swagger-ui.html>
- Health: <http://localhost:8080/actuator/health>

Stop the database with `docker compose down` (add `-v` to also delete the data).

> Port **5433** is used because 5432 is taken by the PostgreSQL installed on Windows.

## Profiles

| Profile | Database                     | Used by                          |
|---------|------------------------------|----------------------------------|
| `dev`   | PostgreSQL in Docker (5433)  | `spring-boot:run` (default)      |
| `test`  | H2 in memory                 | Tests (`@ActiveProfiles("test")`) |

The `dev` connection can be changed with the `DB_URL`, `DB_USER` and `DB_PASSWORD` environment
variables.

## Tests and quality checks

```bash
./mvnw test               # run the JUnit tests only
./mvnw verify             # Checkstyle + tests + JaCoCo report + Spotless check (same as CI)
./mvnw spotless:apply     # fix the formatting automatically
```

- Tests use H2, so they do **not** need Docker.
- Coverage report: `target/site/jacoco/index.html`.
- Tests for phases that have not started yet are marked `@Disabled("ALI-<n>")`.

## Project structure

```
src/main/java/com/alison/spacesim
├── domain        plain Java model and business rules (no Spring)
├── persistence   JPA entities and repositories
├── service       use cases and transactions
├── web           REST controllers, DTOs and error handling
└── config        Spring configuration
src/main/resources/static   Mission Control frontend (HTML + CSS + JS)
```

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for the git workflow (branches, commits, pull requests).
