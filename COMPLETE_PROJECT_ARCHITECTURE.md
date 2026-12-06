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
    IaC[Terraform Kubernetes namespace lab]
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
    IaC -.->|plan only, namespace absent| Kind
    Ansible -.->|read-only facts/check mode| Dev
    AWS -.->|offline skeletons only| Dev
```

## Boundaries and current state

- The Java API uses Java 21, Maven, JUnit, JaCoCo, and PostgreSQL JDBC.
- GitHub Actions runs build/test and source security checks for pull requests.
  Its Docker Hub publishing job is restricted to successful `main` workflows.
- Jenkins is configured for SCM `*/main` with `Jenkinsfile` at the repository
  root. The SSH agent was online and host-key verified. The Jenkinsfile is
  present on main; the `jenkins-5` Docker Hub tag exists, but anonymous
  Jenkins API access returned 403, so build stages were not verified.
- Local Docker Compose retains the existing PostgreSQL data volume. The
  existing Compose API container is stopped due to a stale Docker Desktop/WSL
  mount; a separate read-only verification container worked.
- Vercel and Neon are existing production services and were not changed.
- Kind is resource-capped at 2 CPU / 2 GiB. Helm is 1/1, but the latest
  inspection showed 6 API server, 27 controller-manager, and 25 scheduler
  restarts; control-plane stability is unresolved.
- Monitoring covers Docker Desktop VM/container host metrics; application
  metrics are not currently exposed.
- Terraform and Ansible examples are local-only. No AWS resources or
  LocalStack account/token were used.
