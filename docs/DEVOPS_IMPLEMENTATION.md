# DevOps Implementation

This page is a status-oriented index. Existing root-level guides remain the detailed source for commands and safety notes.

| Stage | Implementation | Evidence collected | Boundary |
|---|---|---|---|
| Source and Maven | Java 21, Maven, JUnit 5, JaCoCo | `mvn -B verify` passed; 8/8 tests | One application class; no separate controller/service/repository layers |
| GitHub Actions | Build, test/security, then main-only Docker job | Main run [47639520500](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47639520500) passed | Image publication is not a Kubernetes deployment |
| Docker | Multi-stage Dockerfile, non-root runtime | CI built the image; Compose PostgreSQL is healthy | Existing `compose-java-api` is stopped with exit 127; it was not restarted |
| Jenkins | SCM pipeline with Maven, Docker, Trivy and Docker Hub stages | Public `jenkins-5` tag exists | Anonymous Jenkins API returned 403; authenticated stage view remains pending |
| Trivy | Source vuln/misconfig, separate secret scan, sanitized report, image scan | Main workflow completed the scan and push jobs successfully | Results are time-bound to that workflow run |
| Docker Hub | `hhmystic/java-devops-app` | `latest` and main-SHA tag share an `amd64` digest | No credentials are documented or exposed |
| Terraform | Local `terraform_data` and optional Kind namespace | `fmt -check` and `validate` passed | Namespace absent; no plan/apply in this task |
| Ansible | Local, read-only preflight | Syntax and default check-mode passed; changed 0 | Host-change examples default off; Kind inspection disabled |
| Kubernetes/Helm | Kind `devops-lab`; Helm `devops-api` release | Node Ready, API `/readyz` returned `ok`, release 1/1 | Control-plane and app restarts remain high; no database in Kind |
| Monitoring | Node Exporter, Prometheus, Grafana | One target up; 11 dashboard panels provisioned | No Kubernetes or application scrape targets |
| AWS/LocalStack | Offline AWS CLI examples | Existing guide documents skeleton-only commands | No AWS account call, paid resource, or LocalStack auth token |

Detailed guides: [implementation commands](../DEVOPS_IMPLEMENTATION_GUIDE.md), [Docker](../DOCKER_GUIDE.md), [Jenkins](../JENKINS_PIPELINE.md), [Trivy](../SECURITY_TRIVY.md), [Terraform](../TERRAFORM_GUIDE.md), [Ansible](../ANSIBLE_GUIDE.md), [Kubernetes/Helm](../KUBERNETES_GUIDE.md), and [monitoring](../MONITORING_GUIDE.md).
