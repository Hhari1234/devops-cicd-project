# Docker Build

[`Dockerfile`](../../Dockerfile) builds with Maven and Eclipse Temurin 21, then runs the shaded JAR in a Temurin 21 JRE image. The runtime uses non-root UID/GID 10001 and exposes port 8080.

The main GitHub Actions image job passed on run [47639520500](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47639520500). The root [`compose.yaml`](../../compose.yaml) defines PostgreSQL and the Java API, but the live API container was observed stopped (`Exited (127)`). PostgreSQL was healthy; neither container nor volume was changed during this audit.
