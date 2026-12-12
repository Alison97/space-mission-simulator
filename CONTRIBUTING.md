# Cómo contribuir: el flujo git paso a paso

Esta guía es para trabajar en una issue de Linear (por ejemplo **ALI-7**) desde que la tomas
hasta que llega a `main`.

> `main` está protegida: **no se puede hacer push directo**. Todo entra por un Pull Request (PR)
> con el CI en verde y se une con **squash merge** (todos tus commits se convierten en uno).

Los comandos funcionan en **Git Bash** y en **PowerShell**. En PowerShell, escribe `.\mvnw` en
lugar de `./mvnw`.

---

## 0. Antes de empezar

1. En Linear, pasa la issue a **In Progress**.
2. Actualiza tu `main` local:

   ```bash
   git switch main
   git pull
   ```

## 1. Crea una rama

Formato: `<tipo>/ALI-<n>-short-description`, en inglés, en minúsculas y con guiones.

| Tipo       | Cuándo                                  |
|------------|-----------------------------------------|
| `feature/` | Funcionalidad nueva                     |
| `fix/`     | Corrección de un error                  |
| `test/`    | Solo tests                              |
| `docs/`    | Solo documentación                      |
| `chore/`   | Configuración, dependencias, CI         |

```bash
git switch -c feature/ALI-7-mission-status-enum
```

## 2. Programa y haz commits pequeños

1. Quita el `@Disabled("ALI-7")` de los tests de tu issue.
2. Completa los `// TODO(ALI-7)` hasta que los tests pasen:

   ```bash
   ./mvnw test
   ```

3. Antes de cada commit, formatea el código y revisa todo como lo hará el CI:

   ```bash
   ./mvnw spotless:apply
   ./mvnw verify
   ```

4. Guarda tu avance con un commit. Usa **Conventional Commits**, en inglés:

   ```bash
   git status                 # mira qué cambió
   git add .                  # prepara los cambios
   git commit -m "feat: add MissionStatus enum with final states"
   ```

| Prefijo     | Uso                                           |
|-------------|-----------------------------------------------|
| `feat:`     | Funcionalidad nueva                           |
| `fix:`      | Corrección de un error                        |
| `test:`     | Agregar o cambiar tests                       |
| `refactor:` | Mejorar el código sin cambiar su comportamiento |
| `docs:`     | Documentación                                 |
| `chore:`    | Configuración y tareas de mantenimiento       |
| `ci:`       | Cambios en el CI                              |

> Un commit = una idea. Mejor 4 commits pequeños que 1 gigante.

## 3. Sube la rama

La primera vez:

```bash
git push -u origin feature/ALI-7-mission-status-enum
```

Las siguientes veces basta con:

```bash
git push
```

## 4. Abre el Pull Request

```bash
gh pr create --base main --fill
```

O desde GitHub, con el botón **Compare & pull request**. Llena la plantilla: issue, qué
hiciste, cómo lo probaste, qué aprendiste y checklist.

Título del PR (será el mensaje del commit final en `main`):

```
feat: add MissionStatus enum (ALI-7)
```

## 5. CI y revisión

- El CI corre en cada push: formato (Spotless) → estilo (Checkstyle) → tests (JUnit) → cobertura (JaCoCo).
- Si algo falla, abre el check en la pestaña **Checks** del PR, corrige en tu rama, haz commit
  y vuelve a hacer push. El PR se actualiza solo.
- Claude revisa el PR. Los comentarios **bloqueantes** se corrigen antes del merge. Las
  **sugerencias** son opcionales.
- Resuelve cada conversación cuando la atiendas (GitHub lo exige para hacer merge).

## 6. Squash merge

Con el CI en verde y las conversaciones resueltas:

```bash
gh pr merge --squash
```

O en GitHub: **Squash and merge**. La rama remota se borra sola.

## 7. Actualiza tu `main` y limpia

```bash
git switch main
git pull
git branch -d feature/ALI-7-mission-status-enum
```

> Si `git branch -d` dice que la rama "no está totalmente unida", es normal después de un
> squash merge. Usa `git branch -D ...` (con D mayúscula) **solo si el PR ya está unido**.

En Linear, pasa la issue a **Done**. 🚀

---

## Problemas comunes

| Problema                                     | Solución                                                     |
|----------------------------------------------|--------------------------------------------------------------|
| El CI falla en **Format (Spotless)**         | `./mvnw spotless:apply`, commit y push                       |
| El CI falla en **Style (Checkstyle)**        | Lee el mensaje: indica el archivo, la línea y la regla       |
| `push` rechazado a `main`                    | Es lo esperado: crea una rama y abre un PR                   |
| Hiciste commits en `main` por error          | `git switch -c feature/ALI-n-...` (la rama se lleva los commits). Luego `git switch main` y `git reset --hard origin/main` |
| `main` avanzó y tu PR tiene conflictos       | `git switch main && git pull && git switch tu-rama && git merge main`, resuelve, commit y push |
| `mvnw` dice que la versión de Java no es válida | Revisa que `JAVA_HOME` apunte al JDK 21                       |
