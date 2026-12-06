# PostgreSQL

The existing Compose database container is `compose-postgres`, published on host port 5434 and internally on port 5432. The container reports healthy. A previous read-only aggregate query returned two employee rows.

## Check service readiness

```powershell
docker exec compose-postgres pg_isready -U devops -d devopsdb
```

## Read only an aggregate

```powershell
docker exec compose-postgres psql -U devops -d devopsdb -Atc "SELECT COUNT(*) FROM employees;"
```

This returns an aggregate count, not employee records. Never query or print row contents for screenshots. Do not expose passwords, inspect secret files, alter schema/data, restart the container, or remove the `postgres-compose-data` volume.

The Compose Java API container is currently stopped; the database remains healthy. Do not recreate the API container or database as part of this evidence task.
