# LMS CLI (Repository Pattern)

Java 22 console app for Course CRUD with switchable repositories (PostgreSQL, MongoDB, in-memory). Business logic stays unchanged when swapping backends.

## Prerequisites
- Java 22+
- Gradle 8+ (or use the included wrapper: `./gradlew` / `gradlew.bat`)
- Optional: running PostgreSQL and/or MongoDB instances

## Configuration
Set env vars or create a `.env` file in project root. `.env` overrides system env for this app.

- `REPO_TYPE` = `postgres` | `mongo` | `memory` (default `memory`)
- PostgreSQL:
  - `POSTGRES_URL` (default `jdbc:postgresql://localhost:5432/lms`)
  - `POSTGRES_USER` (default `postgres`)
  - `POSTGRES_PASSWORD` (default `postgres`)
- MongoDB:
  - `MONGO_URI` (default `mongodb://localhost:27017`)
  - `MONGO_DB` (default `lms`)

Example `.env`:
```
REPO_TYPE=postgres
POSTGRES_URL=jdbc:postgresql://localhost:5432/lms
POSTGRES_USER=postgres
POSTGRES_PASSWORD=postgres
```

## Run
From project root (Windows PowerShell examples):
```powershell
# Using Gradle wrapper (recommended)
./gradlew.bat run

# Or with Gradle on PATH
# gradle run
```

Switch repo at runtime via menu option 6.

## Behavior notes
- Postgres repo auto-creates table `courses` if missing.
- In-memory repo available for quick testing.
- Mongo and Postgres connections use values from env or .env.
