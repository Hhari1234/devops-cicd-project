# Jenkins

**What it does:** Jenkins is an automation server that runs CI/CD pipelines. **Why here:** it is an independent alternative pipeline to GitHub Actions (separate lab). **Shell:** Windows PowerShell.

The checked-in pipeline is [`Jenkinsfile`](../../Jenkinsfile). The configured controller container is `jenkins-lab` on host port 8085; the SSH agent container is `jenkins-docker-agent` on port 2222.

## Check that the services are running

```powershell
docker ps --filter name=jenkins-lab --format "table {{.Names}}\t{{.Status}}\t{{.Ports}}"
docker ps --filter name=jenkins-docker-agent --format "table {{.Names}}\t{{.Status}}\t{{.Ports}}"
```

Open `http://localhost:8085` in a browser and authenticate using the user's existing Jenkins session. Do not print or copy credentials, private keys, or secret environment values.

## Pipeline stages

The pipeline checks Java 21, Maven, Docker, and Trivy; runs `mvn -B clean verify`; builds an image; runs a filesystem vulnerability/misconfiguration scan; runs secret scanning separately and sanitizes/removes its raw report; scans the image; then pushes only after scans succeed. JUnit, JaCoCo, and sanitized reports are archived.

## Verification boundary

Anonymous Jenkins API access returned HTTP 403 during this evidence run. An existing `jenkins-5` Docker Hub tag does not prove a Jenkins build or push stage succeeded. Confirm a real authenticated build and stage view before recording PASS.

The Jenkins pipeline deletes its own workspace before checkout and after the build. Do not execute manual cleanup or remove containers, volumes, or credentials to capture evidence.
