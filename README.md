<div align="center">

# End-to-End DevOps CI/CD Automation Platform

**A hands-on Java platform that takes code from commit to container to cloud, with automated build, testing, security scanning, image publishing, infrastructure automation, and monitoring.**

<p>
  <img src="https://skillicons.dev/icons?i=java,maven,git,github,githubactions,jenkins,docker,kubernetes,terraform,ansible,prometheus,grafana,postgres,bash,powershell" alt="Technology stack icons" />
</p>

<p>
  <img src="https://img.shields.io/badge/Status-Active-brightgreen?style=for-the-badge&logo=github&logoColor=white" alt="Status" />
  <img src="https://img.shields.io/badge/Branch-main-blue?style=for-the-badge&logo=git&logoColor=white" alt="Main branch" />
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21" />
  <img src="https://img.shields.io/badge/Maven-3.10-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven" />
  <img src="https://img.shields.io/badge/Docker-29.5-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker" />
  <img src="https://img.shields.io/badge/GitHub_Actions-CI-2088FF?style=for-the-badge&logo=githubactions&logoColor=white" alt="GitHub Actions" />
  <img src="https://img.shields.io/badge/Jenkins-CI-D24939?style=for-the-badge&logo=jenkins&logoColor=white" alt="Jenkins" />
  <img src="https://img.shields.io/badge/Kubernetes-1.34-326CE5?style=for-the-badge&logo=kubernetes&logoColor=white" alt="Kubernetes" />
  <img src="https://img.shields.io/badge/Terraform-1.17-7B42BC?style=for-the-badge&logo=terraform&logoColor=white" alt="Terraform" />
  <img src="https://img.shields.io/badge/Ansible-Lab-EE0000?style=for-the-badge&logo=ansible&logoColor=white" alt="Ansible" />
  <img src="https://img.shields.io/badge/Prometheus-Monitoring-E6522C?style=for-the-badge&logo=prometheus&logoColor=white" alt="Prometheus" />
  <img src="https://img.shields.io/badge/Grafana-Dashboards-F46800?style=for-the-badge&logo=grafana&logoColor=white" alt="Grafana" />
</p>

<sub>Badges show the primary branch, languages, and tool versions used in this repository. No stars, downloads, coverage percentages, or production claims are asserted.</sub>

</div>

---

## Table of Contents

- [Overview](#overview)
- [Technology Stack](#technology-stack)
- [Architecture](#architecture)
- [CI/CD Pipeline](#cicd-pipeline)
- [Key Features](#key-features)
- [Screenshot Gallery](#screenshot-gallery)
- [Installation & Quick Start](#installation--quick-start)
- [Repository Structure](#repository-structure)
- [Documentation](#documentation)
- [Monitoring & Infrastructure](#monitoring--infrastructure)
- [Security & Engineering Practices](#security--engineering-practices)
- [Limitations & Current Status](#limitations--current-status)

---

## Overview

This is a working DevOps portfolio project, not a slide deck. A small Java service is compiled with Maven, unit-tested with JUnit, measured with JaCoCo, scanned for vulnerabilities and secrets with Trivy, containerized, and published to Docker Hub by GitHub Actions. Jenkins is implemented as a separate, independent pipeline. Terraform, Ansible, Kubernetes (Kind), Helm, Prometheus, and Grafana are real local labs that run alongside, not inside, the CI workflow.

**What a reviewer can learn in 30 seconds:**

- How a commit flows automatically from Git to a published container image.
- How automated testing and coverage gate quality.
- How security scanning (vulnerability, configuration, and secret) is enforced in CI.
- How infrastructure and configuration are expressed as code.
- How local orchestration and monitoring are wired together.
- Where the real boundaries and current limitations are, stated honestly.

---

## Technology Stack

> Only technologies actually present in this repository are listed. Configuration-only or lab-only tools are marked as such.

### Application Development

| Tool | Role | Status |
|---|---|---|
| <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white" alt="Java" /> | Application language | In use (`src/main/java`) |
| <img src="https://img.shields.io/badge/Maven-3.10-C71A36?logo=apachemaven&logoColor=white" alt="Maven" /> | Build and dependency management | In use (`pom.xml`) |
| <img src="https://img.shields.io/badge/JUnit-5-25A162" alt="JUnit" /> | Unit testing | In use (`AppTest.java`) |
| <img src="https://img.shields.io/badge/JaCoCo-Coverage-152347" alt="JaCoCo" /> | Coverage reporting | Configured (`pom.xml`) |

### Version Control & CI/CD

| Tool | Role | Status |
|---|---|---|
| <img src="https://img.shields.io/badge/Git-Version_Control-F05032?logo=git&logoColor=white" alt="Git" /> | Source control | In use |
| <img src="https://img.shields.io/badge/GitHub-Hosting-181717?logo=github&logoColor=white" alt="GitHub" /> | Remote and CI host | In use |
| <img src="https://img.shields.io/badge/GitHub_Actions-Primary_CI-2088FF?logo=githubactions&logoColor=white" alt="GitHub Actions" /> | Primary pipeline | In use (`.github/workflows/ci.yml`) |
| <img src="https://img.shields.io/badge/Jenkins-Alternative_CI-D24939?logo=jenkins&logoColor=white" alt="Jenkins" /> | Independent pipeline | Configured (`Jenkinsfile`), published image lab |

### Containers & Security

| Tool | Role | Status |
|---|---|---|
| <img src="https://img.shields.io/badge/Docker-Containers-2496ED?logo=docker&logoColor=white" alt="Docker" /> | Container runtime | In use (`Dockerfile`) |
| <img src="https://img.shields.io/badge/Docker_Compose-Multi--container-2496ED?logo=docker&logoColor=white" alt="Compose" /> | Local multi-container stack | In use (`compose.yaml`) |
| <img src="https://img.shields.io/badge/Docker_Hub-Registry-2496ED?logo=docker&logoColor=white" alt="Docker Hub" /> | Image registry | Published by CI |
| <img src="https://img.shields.io/badge/Trivy-Security_Scanning-1904DA" alt="Trivy" /> | Vulnerability / config / secret scan | In use (CI + Jenkins) |

### Infrastructure as Code & Configuration Management

| Tool | Role | Status |
|---|---|---|
| <img src="https://img.shields.io/badge/Terraform-IaC_Lab-7B42BC?logo=terraform&logoColor=white" alt="Terraform" /> | Provision a lab namespace | Lab (`infra/terraform/`), validated only |
| <img src="https://img.shields.io/badge/Ansible-Config_Lab-EE0000?logo=ansible&logoColor=white" alt="Ansible" /> | Read-only preflight playbook | Lab (`ansible/`), execution blocked (not installed) |

### Container Orchestration

| Tool | Role | Status |
|---|---|---|
| <img src="https://img.shields.io/badge/Kubernetes-Orchestration-326CE5?logo=kubernetes&logoColor=white" alt="Kubernetes" /> | Local cluster | Lab (Kind `devops-lab`) |
| <img src="https://img.shields.io/badge/Kind-Local_Kubernetes-326CE5" alt="Kind" /> | Runs the cluster in Docker | In use |
| <img src="https://img.shields.io/badge/Helm-Packaging-0F1689" alt="Helm" /> | Deploys the API chart | Lab (`helm/devops-api/`) |

### Monitoring & Observability

| Tool | Role | Status |
|---|---|---|
| <img src="https://img.shields.io/badge/Prometheus-Metrics-E6522C?logo=prometheus&logoColor=white" alt="Prometheus" /> | Metrics collection | Lab (`monitoring/prometheus/`) |
| <img src="https://img.shields.io/badge/Grafana-Dashboards-F46800?logo=grafana&logoColor=white" alt="Grafana" /> | Visualization | Lab (`monitoring/grafana/`) |
| <img src="https://img.shields.io/badge/Node_Exporter-Host_Metrics-7CB342" alt="Node Exporter" /> | Host metrics target | In use (target `UP`) |

### Database

| Tool | Role | Status |
|---|---|---|
| <img src="https://img.shields.io/badge/PostgreSQL-Relational_DB-4169E1?logo=postgresql&logoColor=white" alt="PostgreSQL" /> | Application database | In use (Compose `compose-postgres`) |
| <img src="https://img.shields.io/badge/Neon-Serverless_PG-00E599" alt="Neon" /> | Optional hosted Postgres | Configuration support only |

---

## Architecture

The primary path is fully automated in GitHub Actions. Jenkins is an independent pipeline. The infrastructure and monitoring labs are **not** triggered by GitHub Actions.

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
    GH --> Jenkins["Jenkins (independent)"]
    Jenkins --> Hub
    Hub -. "manual / lab" .-> K8s["Kubernetes + Helm"]
    K8s --> Prom["Prometheus"]
    Prom --> Graf["Grafana"]
```

> Solid arrows are automated steps confirmed in the workflow. Dotted arrows are manual or lab-only and are not auto-triggered.

---

## CI/CD Pipeline

The primary workflow ([`.github/workflows/ci.yml`](.github/workflows/ci.yml)) runs on push, pull request, and manual dispatch. It has three jobs:

1. **Checkout** source code.
2. **Set up Java** and Maven.
3. **Compile** the application and **package** the JAR.
4. **Run unit tests** with Maven and produce a **JaCoCo** coverage report.
5. **Trivy source** vulnerability and configuration scan.
6. **Trivy secret** scan, followed by report sanitization.
7. **Fail** the build if source or secret scans find issues.
8. **Build the Docker image**, **scan** it, and **publish to Docker Hub** — this job runs **only on pushes to `main`** (it is skipped on pull requests).

```mermaid
flowchart TD
    A["Checkout"] --> B["Set up Java + Maven"]
    B --> C["Compile + Package JAR"]
    C --> D["JUnit Tests + JaCoCo"]
    D --> E["Trivy Source + Config Scan"]
    E --> F["Trivy Secret Scan + Sanitize"]
    F --> G{"Scans passed?"}
    G -- "no" --> X["Fail build"]
    G -- "yes" --> H["Docker Build + Scan"]
    H --> I["Publish to Docker Hub (main only)"]
```

> **Pipeline boundaries:** the Docker publish stage is conditional and is skipped on pull requests. A skipped publish is not a successful publish. Jenkins ([`Jenkinsfile`](Jenkinsfile)) is a separate pipeline with its own `jenkins-<build-number>` tag path.

---

## Key Features

| Feature | What it does | Source / Docs |
|---|---|---|
| Automated build | Compiles and packages the Java app | [`pom.xml`](pom.xml), [`Dockerfile`](Dockerfile) |
| Automated testing | Runs the JUnit suite | [`src/test/java/com/devops/AppTest.java`](src/test/java/com/devops/AppTest.java) |
| Coverage reporting | Produces a JaCoCo report | [`pom.xml`](pom.xml) |
| CI/CD automation | Build, test, scan, publish | [`.github/workflows/ci.yml`](.github/workflows/ci.yml) |
| Containerization | Packages the app as an image | [`Dockerfile`](Dockerfile), [`compose.yaml`](compose.yaml) |
| Image publishing | Pushes to Docker Hub on `main` | [`.github/workflows/ci.yml`](.github/workflows/ci.yml) |
| Vulnerability & secret scanning | Scans source, config, image, secrets | [`scripts/sanitize_trivy_secrets.py`](scripts/sanitize_trivy_secrets.py) |
| Infrastructure as code | Provisions a lab namespace | [`infra/terraform/main.tf`](infra/terraform/main.tf) |
| Configuration management | Read-only preflight playbook | [`ansible/playbook.yml`](ansible/playbook.yml) |
| Orchestration | Deploys the API via Helm | [`helm/devops-api/Chart.yaml`](helm/devops-api/Chart.yaml) |
| Monitoring | Metrics and dashboards | [`monitoring/prometheus/prometheus.yml`](monitoring/prometheus/prometheus.yml) |
| Database | Relational storage | [`compose.yaml`](compose.yaml) |

---

## Screenshot Gallery

**36 genuine, validated PNG screenshots** are available across 16 folders. Every image is a real capture (public GitHub/Docker Hub pages, local reports, live Prometheus/Grafana, or unmodified read-only command output). The original target of 123 has **not** been reached; see [Limitations](#limitations--current-status).

<details open>
<summary><b>Source Code & Repository</b></summary>

| | |
|---|---|
| [![Repository structure](docs/screenshots/01-project-structure/repository-structure.png)](docs/screenshots/01-project-structure/repository-structure.png) | [![Java source](docs/screenshots/02-source-code/java-source.png)](docs/screenshots/02-source-code/java-source.png) |
| [![JUnit source](docs/screenshots/02-source-code/junit-test-source.png)](docs/screenshots/02-source-code/junit-test-source.png) | [![Maven config](docs/screenshots/02-source-code/pom-configuration.png)](docs/screenshots/02-source-code/pom-configuration.png) |
| [![Git commit / PR](docs/screenshots/03-git-github/git-commit-pr.png)](docs/screenshots/03-git-github/git-commit-pr.png) | |

</details>

<details open>
<summary><b>GitHub Actions & Jenkins</b></summary>

| | |
|---|---|
| [![GitHub Actions success](docs/screenshots/04-github-actions/github-actions-success.png)](docs/screenshots/04-github-actions/github-actions-success.png) | [![GitHub Actions workflow](docs/screenshots/04-github-actions/github-actions-workflow.png)](docs/screenshots/04-github-actions/github-actions-workflow.png) |
| [![Jenkinsfile](docs/screenshots/07-jenkins/jenkinsfile.png)](docs/screenshots/07-jenkins/jenkinsfile.png) | |

</details>

<details open>
<summary><b>Testing & Security Scanning</b></summary>

| | |
|---|---|
| [![JUnit results](docs/screenshots/05-maven-testing/junit-test-results.png)](docs/screenshots/05-maven-testing/junit-test-results.png) | [![JaCoCo coverage](docs/screenshots/05-maven-testing/jacoco-coverage.png)](docs/screenshots/05-maven-testing/jacoco-coverage.png) |
| [![Trivy sanitizer](docs/screenshots/09-trivy-security/trivy-sanitizer.png)](docs/screenshots/09-trivy-security/trivy-sanitizer.png) | [![Trivy scan results](docs/screenshots/09-trivy-security/trivy-scan-results.png)](docs/screenshots/09-trivy-security/trivy-scan-results.png) |

</details>

<details open>
<summary><b>Docker & Docker Hub</b></summary>

| | |
|---|---|
| [![Dockerfile](docs/screenshots/06-docker/dockerfile.png)](docs/screenshots/06-docker/dockerfile.png) | [![Compose config](docs/screenshots/06-docker/compose-configuration.png)](docs/screenshots/06-docker/compose-configuration.png) |
| [![Docker Hub image](docs/screenshots/08-dockerhub/dockerhub-published-image.png)](docs/screenshots/08-dockerhub/dockerhub-published-image.png) | [![Docker Hub tags](docs/screenshots/08-dockerhub/dockerhub-tags.png)](docs/screenshots/08-dockerhub/dockerhub-tags.png) |

</details>

<details open>
<summary><b>Terraform & Ansible</b></summary>

| | |
|---|---|
| [![Terraform config](docs/screenshots/10-terraform/terraform-configuration.png)](docs/screenshots/10-terraform/terraform-configuration.png) | [![Terraform validate](docs/screenshots/10-terraform/terraform-validation.png)](docs/screenshots/10-terraform/terraform-validation.png) |
| [![Terraform plan](docs/screenshots/10-terraform/terraform-plan.png)](docs/screenshots/10-terraform/terraform-plan.png) | [![Ansible playbook](docs/screenshots/11-ansible/ansible-inventory-playbook.png)](docs/screenshots/11-ansible/ansible-inventory-playbook.png) |

</details>

<details open>
<summary><b>Kubernetes & Helm</b></summary>

| | |
|---|---|
| [![Kubernetes nodes](docs/screenshots/12-kubernetes/kubernetes-nodes.png)](docs/screenshots/12-kubernetes/kubernetes-nodes.png) | [![Kubernetes pods](docs/screenshots/12-kubernetes/kubernetes-pods.png)](docs/screenshots/12-kubernetes/kubernetes-pods.png) |
| [![Kubernetes deployments/services](docs/screenshots/12-kubernetes/kubernetes-deployments-services.png)](docs/screenshots/12-kubernetes/kubernetes-deployments-services.png) | [![Kubernetes manifest](docs/screenshots/12-kubernetes/kubernetes-manifest.png)](docs/screenshots/12-kubernetes/kubernetes-manifest.png) |
| [![Helm chart](docs/screenshots/13-helm/helm-chart.png)](docs/screenshots/13-helm/helm-chart.png) | [![Helm release](docs/screenshots/13-helm/helm-release.png)](docs/screenshots/13-helm/helm-release.png) |

</details>

<details open>
<summary><b>Prometheus & Grafana</b></summary>

| | |
|---|---|
| [![Prometheus config](docs/screenshots/14-prometheus/prometheus-configuration.png)](docs/screenshots/14-prometheus/prometheus-configuration.png) | [![Prometheus targets](docs/screenshots/14-prometheus/prometheus-targets.png)](docs/screenshots/14-prometheus/prometheus-targets.png) |
| [![Prometheus query](docs/screenshots/14-prometheus/prometheus-query.png)](docs/screenshots/14-prometheus/prometheus-query.png) | [![Grafana dashboard](docs/screenshots/15-grafana/grafana-dashboard.png)](docs/screenshots/15-grafana/grafana-dashboard.png) |
| [![Grafana CPU/memory](docs/screenshots/15-grafana/grafana-cpu-memory.png)](docs/screenshots/15-grafana/grafana-cpu-memory.png) | [![Grafana disk/network](docs/screenshots/15-grafana/grafana-disk-network.png)](docs/screenshots/15-grafana/grafana-disk-network.png) |
| [![Grafana datasource](docs/screenshots/15-grafana/grafana-datasource.png)](docs/screenshots/15-grafana/grafana-datasource.png) | [![Grafana dashboard JSON](docs/screenshots/15-grafana/grafana-dashboard-json.png)](docs/screenshots/15-grafana/grafana-dashboard-json.png) |

</details>

<details open>
<summary><b>End-to-End Documentation</b></summary>

| |
|---|
| [![End-to-end architecture](docs/screenshots/16-end-to-end-pipeline/end-to-end-architecture.png)](docs/screenshots/16-end-to-end-pipeline/end-to-end-architecture.png) |
| [![End-to-end pipeline](docs/screenshots/16-end-to-end-pipeline/end-to-end-pipeline.png)](docs/screenshots/16-end-to-end-pipeline/end-to-end-pipeline.png) |

</details>

---

## Installation & Quick Start

### Prerequisites

- **Java 21** and **Maven 3.9+** (verified with Java 21, Maven 3.10.0)
- **Docker Desktop** with Docker Compose
- **Git** and a GitHub account; **GitHub CLI (`gh`)** for PR examples
- Optional labs: Terraform, Helm, Trivy, Kind + kubectl, Ansible (in WSL), a running Prometheus/Grafana stack

### Clone and build

```powershell
git clone https://github.com/Hhari1234/devops-cicd-project.git
cd devops-cicd-project
mvn -B clean verify
```

**Expected:** `BUILD SUCCESS`, the JUnit summary, and a JaCoCo report at `target/site/jacoco/index.html`.

### Run with Docker

```powershell
docker compose up -d --build
docker compose ps
```

**Expected:** `compose-postgres` reports `healthy`. Stop with `docker compose stop` when done. Do not run `docker compose down` or prune commands.

### Environment configuration

Provide local values via environment variables or a local `.env` file (never commit it). The API reads `PORT` (then `SERVER_PORT`, default `8080`) and `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD` (or `DB_PASSWORD_FILE` for Compose). Never print secret values.

> **PowerShell vs WSL Bash:** commands above are Windows PowerShell. WSL Bash is only required for the Ansible lab (see [`docs/commands/ANSIBLE.md`](docs/commands/ANSIBLE.md)).

---

## Repository Structure

```text
devops-cicd-project/
├── src/                         # Java application and tests
│   ├── main/java/com/devops/     #   App.java (application + inline JDBC)
│   └── test/java/com/devops/     #   AppTest.java (JUnit tests)
├── .github/workflows/           # GitHub Actions CI (ci.yml)
├── docs/                        # Documentation set
│   ├── commands/                #   14 technology command guides
│   ├── screenshots/             #   36 genuine PNGs in 16 folders
│   └── code-walkthrough/        #   Per-stage walkthroughs
├── ansible/                     # Read-only Ansible lab (playbook, inventory)
├── infra/terraform/             # Terraform IaC lab (main.tf, variables, outputs)
├── kubernetes/                  # Kind config and manifests
├── helm/devops-api/             # Helm chart for the API
├── monitoring/                  # Prometheus + Grafana config and dashboards
├── scripts/                     # Capture, render, and sanitize utilities
├── Dockerfile                   # Multi-stage image build
├── compose.yaml                 # Local multi-container stack
├── Jenkinsfile                  # Independent Jenkins pipeline
└── pom.xml                      # Maven build, JUnit, JaCoCo
```

---

## Documentation

| Area | Guide |
|---|---|
| Command reference (index) | [`docs/commands/COMMAND_REFERENCE.md`](docs/commands/COMMAND_REFERENCE.md) |
| Java / Maven / JUnit / JaCoCo | [`docs/commands/JAVA_MAVEN_TESTING.md`](docs/commands/JAVA_MAVEN_TESTING.md) |
| Git & GitHub | [`docs/commands/GIT_GITHUB.md`](docs/commands/GIT_GITHUB.md) |
| GitHub Actions | [`docs/commands/GITHUB_ACTIONS.md`](docs/commands/GITHUB_ACTIONS.md) |
| Jenkins | [`docs/commands/JENKINS.md`](docs/commands/JENKINS.md) |
| Docker & Compose | [`docs/commands/DOCKER.md`](docs/commands/DOCKER.md) |
| Docker Hub | [`docs/commands/DOCKER_HUB.md`](docs/commands/DOCKER_HUB.md) |
| Trivy | [`docs/commands/TRIVY.md`](docs/commands/TRIVY.md) |
| Terraform | [`docs/commands/TERRAFORM.md`](docs/commands/TERRAFORM.md) |
| Ansible | [`docs/commands/ANSIBLE.md`](docs/commands/ANSIBLE.md) |
| Kubernetes & Kind | [`docs/commands/KUBERNETES_KIND.md`](docs/commands/KUBERNETES_KIND.md) |
| Helm | [`docs/commands/HELM.md`](docs/commands/HELM.md) |
| Prometheus | [`docs/commands/PROMETHEUS.md`](docs/commands/PROMETHEUS.md) |
| Grafana | [`docs/commands/GRAFANA.md`](docs/commands/GRAFANA.md) |
| PostgreSQL | [`docs/commands/POSTGRESQL.md`](docs/commands/POSTGRESQL.md) |

Additional reading: [Architecture](docs/PROJECT_ARCHITECTURE.md), [End-to-end code flow](docs/END_TO_END_CODE_FLOW.md), [Evidence register](docs/PROJECT_EVIDENCE.md), [Screenshot guide](docs/PROJECT_SCREENSHOT_GUIDE.md), [Troubleshooting](docs/TROUBLESHOOTING.md).

---

## Monitoring & Infrastructure

- **Prometheus** scrapes Node Exporter at `http://localhost:19090` (target `UP`). Config: [`monitoring/prometheus/prometheus.yml`](monitoring/prometheus/prometheus.yml).
- **Grafana** at `http://localhost:13000` serves a provisioned 11-panel dashboard from [`monitoring/grafana/dashboards/`](monitoring/grafana/dashboards/).
- **Kubernetes (Kind)** hosts the Helm release; **Terraform** validates a lab namespace (plan-only); **Ansible** provides a read-only preflight.

**Honest health notes:** the Helm release `devops-api` is *deployed* (1 pod ready), but the Kind scheduler/controller-manager are in `CrashLoopBackOff` and the Kubernetes Metrics API is unavailable. Monitoring is configured and Node Exporter is up; application-level Kubernetes metrics are **not** collected. A deployed release is not the same as a fully healthy cluster.

---

## Security & Engineering Practices

- **Trivy** scans filesystem, configuration, image, and secrets; raw secret reports are sanitized before upload ([`scripts/sanitize_trivy_secrets.py`](scripts/sanitize_trivy_secrets.py)).
- **Secret hygiene:** `.env`, `.env.neon`, and `secrets/` are git-ignored and never printed or captured.
- **Docker best practices:** multi-stage build, non-root runtime user, minimal runtime image.
- **Automated testing** with JUnit and JaCoCo gates merges.
- **Infrastructure safety:** Terraform `prevent_destroy` guard; no `apply`/`destroy`; labs are isolated from CI.

---

## Limitations & Current Status

- **36 genuine, validated screenshots** are available. The original target of **123** has **not** been reached.
- **Five capture blockers** remain (not fabricated):
  1. Jenkins build page - anonymous API returns HTTP 403 (authentication required).
  2. Jenkins stage-view page - authentication required.
  3. Jenkins Docker Hub push page - authentication required.
  4. Ansible execution - Ansible is not installed on the verification host.
  5. VS Code Project Explorer - no OS-level desktop window capture tool.
- Kubernetes is in a degraded state (scheduler/controller-manager `CrashLoopBackOff`; Metrics API unavailable).
- Terraform is validated and plan-only; no `apply` was run.
- The infrastructure and monitoring labs are independent, not auto-deployed by GitHub Actions.

---

<div align="center">
<sub>Built and verified as a hands-on DevOps engineering portfolio. No fabricated metrics, outputs, or screenshots.</sub>
</div>