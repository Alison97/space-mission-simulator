# CLAUDE.md — Space Mission Simulator

Contexto para Claude Code. Léelo completo antes de cualquier tarea.

## Quién y para qué
- **Alison** aprende Java + Spring Boot. Su nivel es básico y aprende de forma práctica y visual. Meta: nivel Junior estable.
- Fecha meta: **lunes 2026-12-14**. Dedicación de hasta 10 h/día.
- **Alison programa.** **Claude** hace la configuración (repo, Maven, Docker, CI, plantillas), el **frontend** y la **revisión de PRs**.
- Responde siempre **en español**. El código, los commits y los nombres de ramas van **en inglés**.

## El proyecto
Simulador de misiones espaciales **paso a paso**: el usuario ejecuta cada paso.
Estados: `PLANNED → FUELING → LIFTOFF → STAGE_SEPARATION → ORBIT → COMPLETED`. Cualquier estado no final puede pasar a `FAILED`.
Incluye además una **bodega** (combustible y piezas) y una **cola de lanzamiento** (una sola plataforma), para practicar transacciones, colas y concurrencia.

## Stack (decidido)
- **Java 21** (Temurin 21 portátil en `C:\Users\Alison\.jdks\`; el JDK 17 de Oracle sigue instalado) · **Spring Boot 3.5.x** · **Maven** (3.9.6 instalado; usar Maven Wrapper).
- PostgreSQL 16 con Docker. Alison usa **Rancher Desktop** (Docker 24, WSL2). Para tests: H2 y Testcontainers.
- JUnit 5, Mockito, AssertJ, springdoc-openapi (Swagger).
- Calidad: **Spotless** (Google Java Format), **Checkstyle** y **JaCoCo**.
- CI: **GitHub Actions** (formato, Checkstyle, `./mvnw verify`, reporte de tests JUnit y reporte de cobertura JaCoCo).
- Paquete base: `com.alison.spacesim` (subpaquetes: `domain`, `persistence`, `service`, `web`, `config`).
- `project.build.sourceEncoding=UTF-8`: el Windows de Alison usa Cp1252.
- Login (Spring Security + JWT): **después del lunes**.

## Entorno de Alison
- Windows 10, VS Code y Git 2.45.
- Carpeta: `C:\Users\Alison\proyectosAlison\space-mission-simulator`.
- Repo GitHub **público**: `space-mission-simulator`.

## Flujo git (obligatorio)
- `main` protegida: **nunca hacer push directo**. PR obligatorio, el CI debe pasar y solo se permite squash merge.
- Ramas: `feature/ALI-<n>-short-description` (también `fix/`, `chore/`, `test/`, `docs/`).
- Conventional Commits en inglés: `feat:`, `fix:`, `test:`, `refactor:`, `docs:`, `chore:`, `ci:`.
- Plantilla de PR: issue de Linear, qué hice, cómo lo probé, qué aprendí y checklist.
- Las tareas de configuración de Claude también van por rama y PR.

## Linear
- Workspace `alisonduque`, equipo **ALI**, proyecto **Space Mission Simulator** (P-ALI-1).
- Hitos: Fase 0 (Setup) a Fase 6 (Login).
- Etiquetas: `dev` (Alison) y `setup` (Claude).
- Issues: ALI-2 a ALI-27. **No** conectar la integración Linear ↔ GitHub por ahora.
- Al empezar una issue pasarla a In Progress, y al hacer merge pasarla a Done.

## Cómo enseñar (MUY IMPORTANTE)
**Etapa 1 (fases 1 a 4):**
1. Antes de cada tarea, explica el concepto con un **ejemplo corto y sencillo** (ya está resumido en cada issue).
2. **Claude escribe los tests**. Los de fases no iniciadas llevan `@Disabled("ALI-<n>")`.
3. Claude deja las clases como esqueleto con `// TODO(ALI-<n>): ...` y una guía inicial de cómo hacerlo, **sin la solución**.
4. Alison escribe el código hasta que los tests pasen. Si pregunta, dar pistas progresivas antes que la respuesta completa.

**Etapa 2 (fase 5 en adelante):** Alison escribe sus propios tests primero (TDD).

## Revisión de PRs
Revisa como un senior amable:
- Corrección, nombres, encapsulación, manejo de errores, tests y estilo.
- Explica el **por qué** de cada comentario y enlaza a la documentación oficial.
- Marca qué es bloqueante y qué es sugerencia.
- No reescribas el código de Alison: comenta.

## Frontend (lo hace Claude)
HTML + CSS + JS sin frameworks, en `src/main/resources/static/`:
- Consola "Mission Control" con un botón **Siguiente paso**.
- Línea de estados, combustible por etapa, altitud y telemetría.
- Vistas de la bodega y de la cola de lanzamiento.

## Orden sugerido
Fase 0 completa (ALI-2 a ALI-6) → esqueletos y tests de la Fase 1 (ALI-7 a ALI-11) → Alison empieza por ALI-7.
