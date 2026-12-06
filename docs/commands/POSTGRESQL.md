# PostgreSQL

**What it does:** PostgreSQL is a relational database. Here it stores the Java API's `employees` data.

**Why in this project:** The application connects to PostgreSQL (local Docker Compose, or Neon in production). The Compose database is a local lab dependency, not a pipeline step.

**Shell:** Windows PowerShell.

**Install / version check:**

```powershell
docker exec compose-postgres psql --version
```

Expected: a `psql (PostgreSQL 1x.x)` line.

## Check service readiness (safe)

The Compose database container is `compose-postgres`, published on host port 5434 and internally on port 5432. The container reports healthy.

```powershell
docker exec compose-postgres pg_isready -U devops -d devopsdb
```

Expected: `compose-postgres:5432 - accepting connections`.

## Read only an aggregate (safe)

```powershell
docker exec compose-postgres psql -U devops -d devopsdb -Atc "SELECT COUNT(*) FROM employees;"
```

Expected: a single integer count. This returns an aggregate count, not employee records. Never query or print row contents for screenshots.

## Troubleshooting

- `container not found` — the Compose DB is not running; check `docker ps` (do not recreate it for evidence).
- `role "devops" does not exist` — wrong user; confirm the Compose environment (do not print secrets).
- `could not connect` — use `pg_isready` first to confirm readiness.

## Workflow connection and safety

PostgreSQL is a local Compose dependency (with an optional Neon production integration). Do not expose passwords, inspect secret files, alter schema/data, restart the container, or remove the `postgres-compose-data` volume. The Compose Java API container is currently stopped; the database remains healthy. Do not recreate the API container or database as part of this evidence task.