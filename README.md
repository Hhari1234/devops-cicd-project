# DevOps CI/CD Project

A hands-on Java CI/CD portfolio project. A small Java application is built and tested with Maven and JUnit, covered by JaCoCo, scanned for security issues, containerized, and published to Docker Hub through GitHub Actions. Jenkins, Terraform, Ansible, Kubernetes, Helm, Prometheus, and Grafana are documented as **separate local labs**, not as one fully automated pipeline.

## 1. Project introduction

This repository demonstrates a realistic DevOps workflow end to end: source control, continuous integration, automated testing, security scanning, container image build and publication, and monitoring. Each technology is real and verifiable, and the documentation separates what is automated in CI from what runs as an independent local lab.

## 2. Technology stack

| Area | Technology |
|---|---|
| Language / build | Java 21, Maven |
| Testing / coverage | JUnit 5, JaCoCo |
| CI (primary) | GitHub Actions |
| CI (alternative) | Jenkins |
| Containers | Docker, Docker Compose |
| Registry | Docker Hub |
| Security | Trivy (filesystem, config, image, secret) |
| Infrastructure as code | Terraform |
| Configuration management | Ansible |
| Orchestration | Kubernetes (Kind), Helm |
| Monitoring | Prometheus, Grafana, Node Exporter |
| Database | PostgreSQL (local Compose, optional Neon) |

## 3. Architecture

The primary path is fully automated in GitHub Actions. Jenkins is an independent pipeline. The local labs (Terraform, Ansible, Kubernetes, Helm, monitoring) are not deployed by GitHub Actions.

```mermaid
flowchart LR
    Developer --> Git
    Git --> GitHub
    GitHub --> Actions
    Actions --> Maven
    Maven --> Tests
    Tests --> Scan
    Scan --> ImageBuild
    ImageBuild --> ImageScan
    ImageScan --> DockerHub
    GitHub --> Jenkins
    Jenkins --> DockerHub
```

See [`docs/PROJECT_ARCHITECTURE.md`](docs/PROJECT_ARCHITECTURE.md) and [`docs/END_TO_END_CODE_FLOW.md`](docs/END_TO_END_CODE_FLOW.md) for the detailed diagrams.

## 4. Features

- Maven build with JUnit tests and JaCoCo coverage.
- Trivy security scanning (filesystem, configuration, image) with secret-report sanitization.
- Docker image build and push to Docker Hub on `main`.
- A separate Jenkins pipeline and publishing path.
- Local infrastructure and monitoring labs (Terraform, Ansible, Kind, Helm, Prometheus, Grafana).
- A verified evidence register with genuine screenshots.

## 5. Prerequisites

- Java 21 and Maven 3.9+ (this verification used Java 21, Maven 3.10.0).
- Docker Desktop with Docker Compose.
- Git and a GitHub account; GitHub CLI (`gh`) for PR examples.
- Optional labs: Terraform, Helm, Trivy, Kind + kubectl, Ansible (in WSL), a running Prometheus/Grafana stack.

## 6. Setup instructions

```powershell
git clone https://github.com/Hhari1234/devops-cicd-project.git
cd devops-cicd-project
```

Copy the example environment if present and provide local values. Never commit `.env`, `.env.neon`, or files under `secrets/`.

## 7. Local execution instructions

```powershell
mvn -B clean verify
```

Expected: `BUILD SUCCESS` with the JUnit test summary and a JaCoCo report under `target/site/jacoco/`.

## 8. Docker execution

```powershell
docker compose up -d --build
docker compose ps
```

Expected: the `compose-postgres` service reports `healthy`. Stop the stack with `docker compose stop` when finished. Do not run `docker compose down`, `docker system prune`, or volume removal; they destroy user data.

## 9. Testing instructions

```powershell
mvn -B test
```

Expected: eight tests run, zero failures/errors. Coverage is written to `target/site/jacoco/index.html`.

## 10. CI/CD workflow

The primary workflow is [`.github/workflows/ci.yml`](.github/workflows/ci.yml). On pull requests and `main` pushes it builds, tests, and runs source security checks; the Docker image scan and publish job runs only on `main` and publishes to Docker Hub after the scan passes. Jenkins ([`Jenkinsfile`](Jenkinsfile)) is a separate pipeline. See [`docs/commands/GITHUB_ACTIONS.md`](docs/commands/GITHUB_ACTIONS.md) and [`docs/commands/JENKINS.md`](docs/commands/JENKINS.md).

## 11. Security scanning

Trivy scans the filesystem, configuration, and built image. Raw secret reports are sanitized by [`scripts/sanitize_trivy_secrets.py`](scripts/sanitize_trivy_secrets.py) before upload. See [`docs/commands/TRIVY.md`](docs/commands/TRIVY.md) and [`SECURITY_TRIVY.md`](SECURITY_TRIVY.md).

## 12. Monitoring setup

Prometheus scrapes Node Exporter at `http://localhost:19090`; Grafana at `http://localhost:13000` displays a provisioned 11-panel dashboard. See [`docs/commands/PROMETHEUS.md`](docs/commands/PROMETHEUS.md), [`docs/commands/GRAFANA.md`](docs/commands/GRAFANA.md), and [`MONITORING_GUIDE.md`](MONITORING_GUIDE.md).

## 13. Documentation links

- [Project overview](docs/PROJECT_OVERVIEW.md) and [architecture](docs/PROJECT_ARCHITECTURE.md)
- [End-to-end code flow](docs/END_TO_END_CODE_FLOW.md) and [pipeline evidence](docs/END_TO_END_PIPELINE_EVIDENCE.md)
- [Evidence register](docs/PROJECT_EVIDENCE.md), [screenshot guide](docs/PROJECT_SCREENSHOT_GUIDE.md), and [completion report](docs/SCREENSHOT_COMPLETION_REPORT.md)
- [Command reference](docs/commands/COMMAND_REFERENCE.md) with a focused guide per technology
- [Implementation summary](docs/DEVOPS_IMPLEMENTATION.md), [technology explanations](docs/TECHNOLOGY_EXPLANATION.md), and [troubleshooting](docs/TROUBLESHOOTING.md)

## 14. Screenshot gallery

The repository contains **36 genuine, validated PNG screenshots** across 16 technology folders. A selection:

| Area | Screenshot |
|---|---|
| Repository | [Repository structure](docs/screenshots/01-project-structure/repository-structure.png) |
| Source | [Java source](docs/screenshots/02-source-code/java-source.png) |
| CI | [GitHub Actions success](docs/screenshots/04-github-actions/github-actions-success.png) |
| Testing | [JUnit results](docs/screenshots/05-maven-testing/junit-test-results.png), [JaCoCo](docs/screenshots/05-maven-testing/jacoco-coverage.png) |
| Containers | [Dockerfile](docs/screenshots/06-docker/dockerfile.png), [Compose](docs/screenshots/06-docker/compose-configuration.png) |
| Security | [Trivy scan](docs/screenshots/09-trivy-security/trivy-scan-results.png) |
| IaC | [Terraform validate](docs/screenshots/10-terraform/terraform-validation.png), [plan](docs/screenshots/10-terraform/terraform-plan.png) |
| Orchestration | [Kubernetes nodes](docs/screenshots/12-kubernetes/kubernetes-nodes.png), [Helm release](docs/screenshots/13-helm/helm-release.png) |
| Monitoring | [Prometheus targets](docs/screenshots/14-prometheus/prometheus-targets.png), [Grafana dashboard](docs/screenshots/15-grafana/grafana-dashboard.png) |

The full embedded gallery is in [`docs/PROJECT_EVIDENCE.md`](docs/PROJECT_EVIDENCE.md).

## 15. Current limitations

The screenshot set is 36 genuine images. Five requested items are **genuinely blocked** and are not fabricated:

1. Jenkins build screenshot - anonymous API returns HTTP 403 (authentication required).
2. Jenkins stage-view screenshot - same authentication requirement.
3. Jenkins Docker Hub push screenshot - same authentication requirement.
4. Ansible execution screenshot - Ansible is not installed on the verification host.
5. VS Code Project Explorer screenshot - no OS-level desktop window capture is available.

Additional honest caveats: the Kind scheduler and controller-manager are in `CrashLoopBackOff`; the Kubernetes Metrics API is unavailable; no Terraform `apply` was run; and the local labs are independent, not auto-deployed by GitHub Actions.