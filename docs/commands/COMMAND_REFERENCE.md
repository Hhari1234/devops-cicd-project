# DevOps Command Reference

These are focused command guides for this repository. Commands are examples, not evidence that every operation was executed. Read the safety notes before running anything that builds, scans, or changes state.

| Technology | Guide |
|---|---|
| Java, Maven, JUnit, JaCoCo | [JAVA_MAVEN_TESTING.md](JAVA_MAVEN_TESTING.md) |
| Git and GitHub | [GIT_GITHUB.md](GIT_GITHUB.md) |
| GitHub Actions | [GITHUB_ACTIONS.md](GITHUB_ACTIONS.md) |
| Jenkins | [JENKINS.md](JENKINS.md) |
| Docker and Compose | [DOCKER.md](DOCKER.md) |
| Docker Hub | [DOCKER_HUB.md](DOCKER_HUB.md) |
| Trivy | [TRIVY.md](TRIVY.md) |
| Terraform | [TERRAFORM.md](TERRAFORM.md) |
| Ansible | [ANSIBLE.md](ANSIBLE.md) |
| Kubernetes and Kind | [KUBERNETES_KIND.md](KUBERNETES_KIND.md) |
| Helm | [HELM.md](HELM.md) |
| Prometheus | [PROMETHEUS.md](PROMETHEUS.md) |
| Grafana | [GRAFANA.md](GRAFANA.md) |
| PostgreSQL | [POSTGRESQL.md](POSTGRESQL.md) |

## Environment notes

- Commands are written for Windows PowerShell unless marked **WSL Bash**.
- The Ansible installation and playbook checks run in Ubuntu WSL.
- Current Docker containers, named volumes, networks, and databases are user data. Do not remove, recreate, or reset them.
- Do not read or print `.env`, `.env.neon`, credential stores, password files, Kubernetes Secret values, database rows, private keys, or raw Trivy secret reports.
- Terraform examples stop at formatting and validation. No `apply` or `destroy` is included.
- Current Kind state is degraded. Kubernetes commands are read-only unless explicitly stated.
