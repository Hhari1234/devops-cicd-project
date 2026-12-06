# DevOps Command Reference

These are focused command guides for this repository. Commands are examples unless a guide explicitly cites a verified result from the [evidence register](../PROJECT_EVIDENCE.md). Read the safety notes before running anything that builds, scans, or changes state.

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

**Status: Partially captured (genuine command output).** Genuine, unmodified read-only command output for Terraform, Kubernetes, Helm, Trivy, and the Grafana datasource API has been captured as labeled evidence cards (rendered in a browser via [`../../scripts/render_evidence_html.py`](../../scripts/render_evidence_html.py), not a desktop terminal window). An OS-level desktop terminal screenshot and a VS Code window screenshot remain **Blocked** (no desktop/window capture tool is available). Authenticated Jenkins output is **Blocked** (anonymous API returns HTTP 403; no credentials used) and Ansible execution is **Blocked** (ansible is not installed on this host). The embedded gallery and exact limitations are in [`../PROJECT_EVIDENCE.md`](../PROJECT_EVIDENCE.md).

| Guide | Command-output evidence | Related actual browser/report capture |
|---|---|---|
| Java, Maven, JUnit, JaCoCo | [JUnit report](../screenshots/05-maven-testing/junit-test-results.png) (actual local report) | [JaCoCo report](../screenshots/05-maven-testing/jacoco-coverage.png) |
| Git and GitHub | [Commit page](../screenshots/03-git-github/git-commit-pr.png) | - |
| GitHub Actions | [Workflow source](../screenshots/04-github-actions/github-actions-workflow.png) | [Successful run](../screenshots/04-github-actions/github-actions-success.png) |
| Jenkins | Blocked (anonymous API 403) | [Jenkinsfile source](../screenshots/07-jenkins/jenkinsfile.png) |
| Docker and Compose | [Dockerfile](../screenshots/06-docker/dockerfile.png), [Compose file](../screenshots/06-docker/compose-configuration.png) | - |
| Docker Hub | [Image page](../screenshots/08-dockerhub/dockerhub-published-image.png), [tags](../screenshots/08-dockerhub/dockerhub-tags.png) | - |
| Trivy | [Config scan (genuine output)](../screenshots/09-trivy-security/trivy-scan-results.png) | [Sanitizer source](../screenshots/09-trivy-security/trivy-sanitizer.png); no secret values |
| Terraform | [Validation](../screenshots/10-terraform/terraform-validation.png), [plan-only](../screenshots/10-terraform/terraform-plan.png) | [Configuration](../screenshots/10-terraform/terraform-configuration.png) |
| Ansible | Blocked (ansible not installed) | [Playbook source](../screenshots/11-ansible/ansible-inventory-playbook.png) |
| Kubernetes and Kind | [Nodes](../screenshots/12-kubernetes/kubernetes-nodes.png), [pods](../screenshots/12-kubernetes/kubernetes-pods.png), [deployments/services](../screenshots/12-kubernetes/kubernetes-deployments-services.png) | [Manifest source](../screenshots/12-kubernetes/kubernetes-manifest.png) |
| Helm | [Release list (genuine output)](../screenshots/13-helm/helm-release.png) | [Chart metadata](../screenshots/13-helm/helm-chart.png) |
| Prometheus | [Live query](../screenshots/14-prometheus/prometheus-query.png), [targets](../screenshots/14-prometheus/prometheus-targets.png) | - |
| Grafana | [Datasource API (genuine output)](../screenshots/15-grafana/grafana-datasource.png) | [Dashboard](../screenshots/15-grafana/grafana-dashboard.png) |
| PostgreSQL | Blocked (no screenshot; rows never printed) | - |

## Environment notes

- Commands are written for Windows PowerShell unless marked **WSL Bash**.
- The Ansible installation and playbook checks run in Ubuntu WSL.
- Current Docker containers, named volumes, networks, and databases are user data. Do not remove, recreate, or reset them.
- Do not read or print `.env`, `.env.neon`, credential stores, password files, Kubernetes Secret values, database rows, private keys, or raw Trivy secret reports.
- Terraform examples stop at formatting and validation. No `apply` or `destroy` is included.
- Current Kind state is degraded. Kubernetes commands are read-only unless explicitly stated.
