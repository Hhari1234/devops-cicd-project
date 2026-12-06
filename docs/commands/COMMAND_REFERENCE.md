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

## Command screenshot status

**Status: Blocked.** No screenshot of a terminal executing these command guides was saved. The Computer Use safety policy rejected launching PowerShell; no shell-based screen-capture workaround was used. The existing browser/report screenshots are genuine, but they are not represented as terminal output. Their embedded gallery and exact limitations are in [`../PROJECT_EVIDENCE.md`](../PROJECT_EVIDENCE.md).

| Guide | Command-output screenshot | Related actual browser/report capture |
|---|---|---|
| Java, Maven, JUnit, JaCoCo | Blocked | [JUnit report](../screenshots/05-maven-testing/junit-test-results.png), [JaCoCo report](../screenshots/05-maven-testing/jacoco-coverage.png) |
| Git and GitHub | Blocked | [Commit page](../screenshots/03-git-github/git-commit-pr.png) |
| GitHub Actions | Blocked | [Workflow source](../screenshots/04-github-actions/github-actions-workflow.png), [successful run](../screenshots/04-github-actions/github-actions-success.png) |
| Jenkins | Blocked | [Jenkinsfile source](../screenshots/07-jenkins/jenkinsfile.png); authenticated results remain pending |
| Docker and Compose | Blocked | [Dockerfile](../screenshots/06-docker/dockerfile.png), [Compose file](../screenshots/06-docker/compose-configuration.png) |
| Docker Hub | Blocked | [Image page](../screenshots/08-dockerhub/dockerhub-published-image.png), [tags](../screenshots/08-dockerhub/dockerhub-tags.png) |
| Trivy | Blocked | [Sanitizer source](../screenshots/09-trivy-security/trivy-sanitizer.png); no raw report shown |
| Terraform | Blocked | [Configuration](../screenshots/10-terraform/terraform-configuration.png) |
| Ansible | Blocked | [Playbook source](../screenshots/11-ansible/ansible-inventory-playbook.png) |
| Kubernetes and Kind | Blocked | [Manifest source](../screenshots/12-kubernetes/kubernetes-manifest.png); live cluster screenshots remain pending |
| Helm | Blocked | [Chart metadata](../screenshots/13-helm/helm-chart.png) |
| Prometheus | Blocked | [Live query](../screenshots/14-prometheus/prometheus-query.png), [targets](../screenshots/14-prometheus/prometheus-targets.png) |
| Grafana | Blocked | [Dashboard](../screenshots/15-grafana/grafana-dashboard.png) |
| PostgreSQL | Blocked | No screenshot captured |

## Environment notes

- Commands are written for Windows PowerShell unless marked **WSL Bash**.
- The Ansible installation and playbook checks run in Ubuntu WSL.
- Current Docker containers, named volumes, networks, and databases are user data. Do not remove, recreate, or reset them.
- Do not read or print `.env`, `.env.neon`, credential stores, password files, Kubernetes Secret values, database rows, private keys, or raw Trivy secret reports.
- Terraform examples stop at formatting and validation. No `apply` or `destroy` is included.
- Current Kind state is degraded. Kubernetes commands are read-only unless explicitly stated.
