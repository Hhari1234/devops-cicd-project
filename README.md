<div align="center">

<img src="https://skillicons.dev/icons?i=java,maven,git,github,githubactions,jenkins,docker,kubernetes,terraform,ansible,prometheus,grafana,postgres" alt="DevOps technology stack" />

# DevOps CI/CD Project

**A hands-on Java platform engineered to ship from commit to cloud, with automated build, testing, security scanning, container publishing, infrastructure automation, and monitoring.**

<p>
  <img src="https://img.shields.io/github/actions/workflow/status/Hhari1234/devops-cicd-project/ci.yml?label=CI&style=for-the-badge&logo=githubactions&logoColor=white&color=2088FF" alt="GitHub Actions CI" />
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21" />
  <img src="https://img.shields.io/badge/Maven-3.10-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven" />
  <img src="https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker" />
  <img src="https://img.shields.io/badge/Kubernetes-326CE5?style=for-the-badge&logo=kubernetes&logoColor=white" alt="Kubernetes" />
  <img src="https://img.shields.io/badge/Terraform-7B42BC?style=for-the-badge&logo=terraform&logoColor=white" alt="Terraform" />
  <img src="https://img.shields.io/badge/Prometheus-E6522C?style=for-the-badge&logo=prometheus&logoColor=white" alt="Prometheus" />
  <img src="https://img.shields.io/badge/Grafana-F46800?style=for-the-badge&logo=grafana&logoColor=white" alt="Grafana" />
</p>

<sub>Real workflow status · No fabricated metrics, coverage, or production claims.</sub>

</div>

<br>

## Contents

[Overview](#overview) · [Architecture](#architecture) · [CI/CD Pipeline](#cicd-pipeline) · [Tech Stack](#technology-stack) · [Features](#key-features) · [Screenshots](#screenshots) · [Quick Start](#quick-start) · [Structure](#repository-structure) · [Docs](#documentation) · [Security & Limits](#security--limitations) · [Roadmap](#future-improvements)

---

## Overview

A compact Java service becomes a published container through a fully automated GitHub Actions pipeline, while Jenkins, Terraform, Ansible, Kubernetes, Helm, Prometheus, and Grafana run as **independent local labs** — not as one mega-pipeline.

| Layer | What is real |
|---|---|
| **Automated in CI** | Maven build → JUnit + JaCoCo → Trivy source/config/secret scans → Docker build/scan → Docker Hub publish (on `main`) |
| **Configured & available** | Jenkins pipeline, Docker Compose stack, PostgreSQL |
| **Independent labs** | Terraform (validate/plan-only), Ansible (blocked), Kind + Helm, Prometheus + Grafana |
| **Blocked / not reached** | Authenticated Jenkins pages, Ansible execution, VS Code desktop capture, 123-image target (36 genuine today) |

---

## Architecture

```mermaid
flowchart LR
    Dev["Developer"] --> Git["Git"]
    Git --> GH["GitHub"]
    GH --> GHA["GitHub Actions"]
    GHA --> Build["Maven Build"]
    Build --> Test["JUnit + JaCoCo"]
    Test --> Scan["Trivy Scans"]
    Scan --> Image["Docker Image"]
    Image --> Hub["Docker Hub"]
    GH --> JK["Jenkins lab"]
    JK --> Hub
    Hub -. "manual / lab" .-> K8s["Kind + Helm"]
    K8s --> Prom["Prometheus"]
    Prom --> Graf["Grafana"]
```

> Solid = automated and confirmed in the workflow. Dotted = manual or lab-only, never auto-triggered.

---

## CI/CD Pipeline

```mermaid
flowchart TD
    A["Checkout"] --> B["Set up Java + Maven"]
    B --> C["Compile + Package JAR"]
    C --> D["JUnit + JaCoCo"]
    D --> E["Trivy Source + Config"]
    E --> F["Trivy Secret + Sanitize"]
    F --> G{"Scans pass?"}
    G -- "no" --> X["Fail build"]
    G -- "yes" --> H["Docker Build + Scan"]
    H --> I["Publish to Docker Hub (main only)"]
```

> The publish stage is **conditional** and **skipped on pull requests** — a skip is not a successful publish. Jenkins ([`Jenkinsfile`](Jenkinsfile)) is a separate pipeline.

---

## Technology Stack

| Group | Technologies |
|---|---|
| **Application** | <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white" alt="Java" /> <img src="https://img.shields.io/badge/Maven-3.10-C71A36?logo=apachemaven&logoColor=white" alt="Maven" /> <img src="https://img.shields.io/badge/JUnit-5-25A162" alt="JUnit" /> <img src="https://img.shields.io/badge/JaCoCo-152347" alt="JaCoCo" /> |
| **CI/CD** | <img src="https://img.shields.io/badge/GitHub_Actions-2088FF?logo=githubactions&logoColor=white" alt="GHA" /> <img src="https://img.shields.io/badge/Jenkins-D24939?logo=jenkins&logoColor=white" alt="Jenkins" /> <img src="https://img.shields.io/badge/Git-F05032?logo=git&logoColor=white" alt="Git" /> |
| **Containers & Security** | <img src="https://img.shields.io/badge/Docker-2496ED?logo=docker&logoColor=white" alt="Docker" /> <img src="https://img.shields.io/badge/Docker_Hub-2496ED?logo=docker&logoColor=white" alt="Hub" /> <img src="https://img.shields.io/badge/Trivy-1904DA" alt="Trivy" /> |
| **IaC & Config** | <img src="https://img.shields.io/badge/Terraform-7B42BC?logo=terraform&logoColor=white" alt="Terraform" /> <img src="https://img.shields.io/badge/Ansible-EE0000?logo=ansible&logoColor=white" alt="Ansible" /> |
| **Orchestration** | <img src="https://img.shields.io/badge/Kubernetes-326CE5?logo=kubernetes&logoColor=white" alt="K8s" /> <img src="https://img.shields.io/badge/Helm-0F1689" alt="Helm" /> |
| **Observability** | <img src="https://img.shields.io/badge/Prometheus-E6522C?logo=prometheus&logoColor=white" alt="Prom" /> <img src="https://img.shields.io/badge/Grafana-F46800?logo=grafana&logoColor=white" alt="Graf" /> |
| **Database** | <img src="https://img.shields.io/badge/PostgreSQL-4169E1?logo=postgresql&logoColor=white" alt="PG" /> <img src="https://img.shields.io/badge/Neon-00E599" alt="Neon" /> |

<sub>SonarQube is not configured in this repository and is intentionally omitted. Lab-only tools are marked in [Overview](#overview).</sub>

---

## Key Features

| Feature | Status | Source |
|---|---|---|
| Automated build & packaging | Active | [`pom.xml`](pom.xml) |
| Unit testing + coverage | Active | [`AppTest.java`](src/test/java/com/devops/AppTest.java) |
| CI/CD automation | Active | [`.github/workflows/ci.yml`](.github/workflows/ci.yml) |
| Containerization | Active | [`Dockerfile`](Dockerfile) |
| Image publishing to Docker Hub | Active (main) | [`.github/workflows/ci.yml`](.github/workflows/ci.yml) |
| Vulnerability / config / secret scanning | Active | [`sanitize_trivy_secrets.py`](scripts/sanitize_trivy_secrets.py) |
| Infrastructure as code | Lab (plan-only) | [`infra/terraform/main.tf`](infra/terraform/main.tf) |
| Configuration management | Blocked (not installed) | [`ansible/playbook.yml`](ansible/playbook.yml) |
| Orchestration via Helm | Lab | [`helm/devops-api/Chart.yaml`](helm/devops-api/Chart.yaml) |
| Monitoring | Lab | [`monitoring/prometheus/prometheus.yml`](monitoring/prometheus/prometheus.yml) |

---

## Screenshots

Three representative, genuine captures (all 36 live in [`docs/screenshots/`](docs/screenshots/)).

<p align="center">
  <a href="docs/screenshots/04-github-actions/github-actions-success.png">
    <img src="docs/screenshots/04-github-actions/github-actions-success.png" width="46%" alt="GitHub Actions successful run" />
  </a>
  <a href="docs/screenshots/08-dockerhub/dockerhub-published-image.png">
    <img src="docs/screenshots/08-dockerhub/dockerhub-published-image.png" width="46%" alt="Published Docker image" />
  </a>
</p>

<p align="center">
  <a href="docs/screenshots/05-maven-testing/junit-test-results.png">
    <img src="docs/screenshots/05-maven-testing/junit-test-results.png" width="46%" alt="JUnit test results" />
  </a>
</p>

<sub><b>1.</b> GitHub Actions pipeline running successfully · <b>2.</b> Published Docker image on Docker Hub · <b>3.</b> JUnit results — the application's tests passing.</sub>

---

## Quick Start

```powershell
git clone https://github.com/Hhari1234/devops-cicd-project.git
cd devops-cicd-project
mvn -B clean verify          # build + test + JaCoCo report
docker compose up -d --build # local stack (postgres + api)
docker compose ps            # expect compose-postgres = healthy
```

**Expected:** `BUILD SUCCESS`, JUnit summary, and JaCoCo at `target/site/jacoco/index.html`. Configure `DB_HOST`/`DB_PORT`/`DB_NAME`/`DB_USER`/`DB_PASSWORD` (or `DB_PASSWORD_FILE`) via a local `.env` — never commit it. WSL Bash is only needed for the Ansible lab. Do not run `docker compose down` or prune commands.

---

## Repository Structure

```text
devops-cicd-project/
├── src/                     # Java app (main) + JUnit tests
├── .github/workflows/       # GitHub Actions CI (ci.yml)
├── docs/                    # guides · commands/ (14) · screenshots/ (36)
├── ansible/                 # read-only Ansible lab
├── infra/terraform/         # Terraform IaC lab (plan-only)
├── kubernetes/              # Kind config + manifests
├── helm/devops-api/         # Helm chart
├── monitoring/              # Prometheus + Grafana config
├── scripts/                 # capture · render · sanitize
├── Dockerfile · compose.yaml · Jenkinsfile · pom.xml
```

---

## Documentation

[Command reference](docs/commands/COMMAND_REFERENCE.md) · [Java/Maven](docs/commands/JAVA_MAVEN_TESTING.md) · [Git/GitHub](docs/commands/GIT_GITHUB.md) · [GitHub Actions](docs/commands/GITHUB_ACTIONS.md) · [Jenkins](docs/commands/JENKINS.md) · [Docker](docs/commands/DOCKER.md) · [Docker Hub](docs/commands/DOCKER_HUB.md) · [Trivy](docs/commands/TRIVY.md) · [Terraform](docs/commands/TERRAFORM.md) · [Ansible](docs/commands/ANSIBLE.md) · [Kubernetes/Kind](docs/commands/KUBERNETES_KIND.md) · [Helm](docs/commands/HELM.md) · [Prometheus](docs/commands/PROMETHEUS.md) · [Grafana](docs/commands/GRAFANA.md) · [PostgreSQL](docs/commands/POSTGRESQL.md)

More: [Architecture](docs/PROJECT_ARCHITECTURE.md) · [Code flow](docs/END_TO_END_CODE_FLOW.md) · [Evidence](docs/PROJECT_EVIDENCE.md) · [Troubleshooting](docs/TROUBLESHOOTING.md)

---

## Security & Limitations

**Security:** Trivy scans source, config, image, and secrets; raw secret reports are sanitized before upload; `.env`, `.env.neon`, and `secrets/` are git-ignored and never printed; multi-stage, non-root Docker build.

## Recent observability and delivery improvements

- Java service now exposes GET /health (200 OK, DB-independent) and GET /metrics (Prometheus text: http_requests_total, http_errors_total, http_request_duration_seconds, jvm_memory_used_bytes, jvm_threads_live_threads, process_uptime_seconds).
- Maven erify enforces JaCoCo thresholds (LINE >= 0.50, BRANCH >= 0.10).
- Helm chart hardened: Docker Hub image hhmystic/java-devops-app, IfNotPresent pull policy, optional image pull secrets, /health probes, rolling update strategy.
- Prometheus scrapes devops-api and loads monitoring/prometheus/alerts.yml (availability, error rate, latency, heap, node exporter).
- Grafana dashboards: monitoring/grafana/dashboards/devops-java-api.json and kubernetes-workloads.json (latter requires kube-state-metrics).
- CI: SBOM (anchore/sbom-action, SPDX JSON) + Cosign keyless sign/verify with id-token: write; Jenkins resolves IMAGE_SHA, generates SBOM, tags images by commit SHA.

**Limitations (honest):**
- **36** genuine screenshots today; the **123** target is not reached.
- **Blocked:** authenticated Jenkins pages (HTTP 403), Ansible execution (not installed), VS Code desktop capture (no tool).
- Kind is degraded (scheduler/controller-manager `CrashLoopBackOff`; Metrics API unavailable); Terraform is plan-only; labs are not auto-deployed by CI.

---

## Future Improvements

- Authenticate Jenkins to capture build/stage evidence.
- Install Ansible in WSL and record a real check-mode run.
- Add a metrics exporter and a healthy Kubernetes deployment for monitoring.
- Run `terraform apply` in an isolated lab to capture provisioning output.
- Expand genuine evidence toward the 123-image target without fabrication.

---

<div align="center">
<sub>Cinematic, README-only portfolio showcase · No fabricated metrics, outputs, or screenshots.</sub>
</div>