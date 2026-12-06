# Docker and Compose

**What it does:** Docker builds/runs containers; Compose runs multi-container apps. **Why here:** it packages the Java API and runs the local Postgres/monitoring stack. **Shell:** Windows PowerShell.

## Inspect current containers

```powershell
docker ps --format "table {{.Names}}\t{{.Status}}\t{{.Ports}}"
docker compose ps
```

Current relevant containers include `compose-postgres` (healthy), `compose-java-api` (stopped), and the monitoring stack. Do not start, stop, remove, or recreate them for screenshots without explicit approval.

## Validate and build

```powershell
docker compose config -q
docker build --tag devops-cicd-project:local .
```

Compose configuration uses the protected `secrets/db_password.txt` path. Do not open or print it. Building the Dockerfile runs `mvn clean verify` inside the build stage and packages a Java 21 runtime image as non-root UID 10001.

## Inspect an image without starting a container

```powershell
docker image ls devops-cicd-project
docker image inspect devops-cicd-project:local --format '{{.Id}} {{.Os}}/{{.Architecture}}'
```

Avoid printing full container inspection output; it may contain environment configuration. Never use `docker compose down`, `docker rm`, `docker volume rm`, or `docker network rm` as evidence cleanup.
