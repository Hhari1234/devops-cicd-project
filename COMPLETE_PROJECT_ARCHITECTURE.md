# Employee Management DevOps Architecture

This diagram distinguishes existing production services from local labs.
Production was not modified during this audit.

```mermaid
flowchart LR
    Dev[Developer workstation]
    Repo[Git feature branch and pull request]
    Main[GitHub main]
    Actions[GitHub Actions]
    Jenkins[Jenkins controller]
    Agent[Jenkins SSH and Docker agent]
    Image[Local Java 21 container image]
    Dockerfile[Java 21 Dockerfile]
    Hub[Docker Hub image repository]
    Compose[Local Docker Compose API]
    Pg[(Existing local PostgreSQL volume)]
    Vercel[Existing Vercel API]
    Neon[(Existing Neon database)]
    Kind[Kind devops-lab]
    Helm[Helm devops-api]
    Prom[Prometheus]
    Grafana[Grafana and Node Exporter]
    IaC[Terraform local terraform_data lab]
    Ansible[Ansible localhost read-only lab]
    AWS[AWS CLI offline examples]

    Dev --> Repo
    Repo -->|PR tests and source scan| Actions
    Repo -->|review and merge approval| Main
    Main -->|current Jenkins job reads Jenkinsfile| Jenkins
    Jenkins -->|SSH with pinned host key| Agent
    Agent -->|local Docker build and Trivy| Image
    Actions -->|main-only publish stage after scan| Hub
    Dockerfile --> Compose
    Compose --> Pg
    Vercel --> Neon
    Image -->|local image loaded for lab| Kind
    Kind --> Helm
    Grafana -->|queries| Prom
    IaC -.->|no provider, no apply| Dev
    Ansible -.->|read-only facts/check mode| Dev
    AWS -.->|offline skeletons only| Dev
```

## Boundaries and current state

- The Java API uses Java 21, Maven, JUnit, JaCoCo, and PostgreSQL JDBC.
- GitHub Actions runs build/test and source security checks for pull requests.
  Its Docker Hub publishing job is restricted to successful `main` workflows.
- Jenkins is configured for SCM `*/main` with `Jenkinsfile` at the repository
  root. The SSH agent is currently online and host-key verified. Build #2
  failed because `Jenkinsfile` was not present on `main`; the proposed file
  must be reviewed and merged before a Jenkins build can run.
- Local Docker Compose retains the existing PostgreSQL data volume. The
  existing Compose API container is stopped due to a stale Docker Desktop/WSL
  mount; a separate read-only verification container worked.
- Vercel and Neon are existing production services and were not changed.
- Kind is resource-capped at 2 CPU / 2 GiB. Helm is 1/1, but recent
  controller-manager/scheduler restarts mean control-plane stability is
  unresolved.
- Monitoring covers Docker Desktop VM/container host metrics; application
  metrics are not currently exposed.
- Terraform and Ansible examples are local-only. No AWS resources or
  LocalStack account/token were used.
