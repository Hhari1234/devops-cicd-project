# Docker and Compose

## Application image

The [Dockerfile](./Dockerfile) uses Maven with Eclipse Temurin 21 to run
`mvn clean verify`, then copies the packaged JAR into a Temurin 21 JRE image.
The runtime uses non-root UID/GID 10001 and exposes port 8080.

Safe local build and Compose validation:

```powershell
Set-Location C:\Users\harir\devops-cicd-project
mvn -B clean verify
docker build --tag devops-cicd-project:local-lab .
docker compose config --quiet
```

An isolated container build/test previously returned HTTP 200 from `/` and
`/db`; the latter used a read-only query and reported the existing 2 employee
rows. That local test did not push an image. Docker Compose v5.1.4 and Docker
Engine/CLI 29.5.3 were verified on Windows.

## Existing Compose services

The root [compose.yaml](./compose.yaml) defines:

- PostgreSQL 16 Alpine, container `compose-postgres`, host port 5434, using
  the pre-existing named volume `postgres-compose-data`.
- Java API container `compose-java-api`, host port 8082, using the existing
  Compose secret file read-only.

At the latest audit, PostgreSQL was healthy and retained its existing data;
the API container remained stopped because its existing Docker Desktop/WSL
bind-mount source is stale. Do not recreate it or alter the database, secret,
or volume without approval. Use the isolated verification procedure and
inspect its mounts before proposing a repair.

Never use `docker compose down -v`, `docker volume prune`, or
`docker system prune` for this project. The Docker Hub repository
`hhmystic/java-devops-app` was published by the successful main-branch
GitHub Actions run 47639520500. The `latest` and commit-SHA tags point to the
same image digest. The workflow publishes only after a successful `main`
build and image scan; do not manually publish from this local lab.
