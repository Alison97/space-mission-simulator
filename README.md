# Space Mission Simulator

Step-by-step space mission simulator built with Java 17 and Spring Boot.

> Work in progress — see the full README after Phase 0.

## Database (local development)

The `dev` profile (the default) uses PostgreSQL 16 in Docker. With Rancher Desktop running:

```bash
docker compose up -d      # start PostgreSQL on localhost:5433
docker compose ps         # check that it is "healthy"
./mvnw spring-boot:run    # start the app with the dev profile
docker compose down       # stop it (add -v to delete the data)
```

> Port **5433** is used because 5432 is taken by the PostgreSQL installed on Windows.

Tests use the `test` profile with in-memory H2, so they do **not** need Docker.
