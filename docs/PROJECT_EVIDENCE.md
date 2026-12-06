# Project Evidence

## Evidence status

This register separates verified application/pipeline results from screenshot files. **6 of the 123 requested screenshots are saved and visually verified as genuine browser captures.** The Playwright helper is [`capture_browser_evidence.py`](../scripts/capture_browser_evidence.py); it captures allow-listed, unauthenticated pages and validates expected visible text before saving. Terminal and desktop screenshots remain pending: the available computer-use interface cannot export its screen images into repository files, and no synthetic terminal image or shell-based desktop-capture workaround was used. The pending capture inventory and safe procedure are in [`PROJECT_SCREENSHOT_GUIDE.md`](PROJECT_SCREENSHOT_GUIDE.md) and [`screenshots/README.md`](screenshots/README.md).

The source and infrastructure claims below are backed by the live results and configuration references. The authenticated Jenkins build page was not accessible through the anonymous API (HTTP 403). Its `jenkins-5` Docker Hub tag is real, but the stage-view screenshot and build result remain pending direct Jenkins verification. The latest Kind inspection also found the scheduler in `CrashLoopBackOff`; no changes were made to the cluster.

## Requested runtime screenshots

| Screenshot file | Technology / stage | What it demonstrates | Status | Related source | Flow position and limitation |
|---|---|---|---|---|---|
| `screenshots/01-project-structure/repository-structure.png` | Repository | Actual root folders and files | PENDING | Repository root | Starting context; hide unrelated local files |
| `screenshots/02-source-code/vscode-project-explorer.png` | VS Code | Project Explorer and open files | PENDING | Repository root | Development stage; hide secret files |
| `screenshots/02-source-code/java-source.png` | Java | Actual runtime and routes | PENDING | [`App.java`](../src/main/java/com/devops/App.java) | Source before Maven; single class only |
| `screenshots/02-source-code/pom-configuration.png` | Maven | Java, JUnit, Shade, JaCoCo configuration | PENDING | [`pom.xml`](../pom.xml) | Source before build |
| `screenshots/05-maven-testing/junit-test-results.png` | JUnit | 8 tests, zero failures | PENDING | [`AppTest.java`](../src/test/java/com/devops/AppTest.java) | Build verification; no DB integration test |
| `screenshots/05-maven-testing/jacoco-coverage.png` | JaCoCo | 23/66 lines and 2/12 branches covered | PENDING | [`pom.xml`](../pom.xml) | Test report; coverage is limited |
| `screenshots/03-git-github/git-commit-pr.png` | Git/GitHub | Commit `7890f2b` and merged PR #15 | PENDING | [`App.java`](../src/main/java/com/devops/App.java) | Source to review; use GitHub PR page |
| [`screenshots/04-github-actions/github-actions-success.png`](screenshots/04-github-actions/github-actions-success.png) | GitHub Actions | Successful main run 47642492346 | COMPLETED | [Workflow](../.github/workflows/ci.yml) | Genuine public run page; all three jobs passed on `384c01e` |
| `screenshots/07-jenkins/jenkins-build.png` | Jenkins | Authenticated pipeline build result | PENDING - NOT VERIFIED | [`Jenkinsfile`](../Jenkinsfile) | Build UI/API not verified; anonymous API returned 403 |
| `screenshots/07-jenkins/jenkins-stage-view.png` | Jenkins | Actual stage results | PENDING - NOT VERIFIED | [`Jenkinsfile`](../Jenkinsfile) | Do not infer stage status from image tag alone |
| `screenshots/07-jenkins/jenkins-dockerhub-push.png` | Jenkins | Docker Hub Push stage result | PENDING - NOT VERIFIED | [`Jenkinsfile`](../Jenkinsfile) | Never expose credential values |
| [`screenshots/08-dockerhub/dockerhub-published-image.png`](screenshots/08-dockerhub/dockerhub-published-image.png) | Docker Hub | `latest` tag and digest | COMPLETED | [Docker Hub repository](https://hub.docker.com/r/hhmystic/java-devops-app) | Genuine public repository page; page does not display architecture |
| `screenshots/09-trivy-security/trivy-scan-results.png` | Trivy | Source, secret, and image scan steps | PENDING | [Workflow](../.github/workflows/ci.yml), [sanitizer](../scripts/sanitize_trivy_secrets.py) | Main run passed configured gates; do not show raw secrets |
| `screenshots/10-terraform/terraform-validation.png` | Terraform | Formatting and validation output | PENDING | [`main.tf`](../infra/terraform/main.tf) | Validation passed; no apply |
| `screenshots/10-terraform/terraform-plan.png` | Terraform | A reviewed, plan-only change set | PENDING - NO CURRENT PLAN | [`main.tf`](../infra/terraform/main.tf) | No plan was run in this task; prior documented plan was 2 add, 0 change, 0 destroy |
| `screenshots/11-ansible/ansible-execution.png` | Ansible | Syntax and default check-mode results | PENDING | [`playbook.yml`](../ansible/playbook.yml) | Check-mode passed with no changes |
| `screenshots/12-kubernetes/kubernetes-nodes.png` | Kubernetes/Kind | Node status and context | PENDING | [`kind-config.yaml`](../kubernetes/kind-config.yaml) | Read-only check only; cluster health is degraded |
| `screenshots/12-kubernetes/kubernetes-pods.png` | Kubernetes/Kind | Pod status and restart counts | PENDING | [`configmap.yaml`](../kubernetes/configmap.yaml) | Helm pod is running; scheduler is `CrashLoopBackOff` |
| `screenshots/12-kubernetes/kubernetes-deployments-services.png` | Kubernetes/Kind | Raw and Helm deployment/service state | PENDING | [`configmap.yaml`](../kubernetes/configmap.yaml) | Raw deployment 0/0; Helm deployment 1/1 |
| `screenshots/13-helm/helm-release.png` | Helm | Release status and resources | PENDING | [Chart](../helm/devops-api/Chart.yaml) | Release deployed; app database is not in Kind |
| [`screenshots/14-prometheus/prometheus-targets.png`](screenshots/14-prometheus/prometheus-targets.png) | Prometheus | Active Node Exporter target is `UP` | COMPLETED | [`prometheus.yml`](../monitoring/prometheus/prometheus.yml) | Genuine page capture; one target only |
| `screenshots/14-prometheus/prometheus-query.png` | Prometheus | Live Node Exporter PromQL result | PENDING | [`prometheus.yml`](../monitoring/prometheus/prometheus.yml) | No Kubernetes/application metrics |
| `screenshots/15-grafana/grafana-datasource.png` | Grafana | Existing Prometheus datasource health | PENDING | [Datasource provisioning](../monitoring/grafana/provisioning/datasources/prometheus.yml) | Never reveal credentials |
| [`screenshots/15-grafana/grafana-dashboard.png`](screenshots/15-grafana/grafana-dashboard.png) | Grafana | Provisioned automated dashboard | COMPLETED | [Dashboard JSON](../monitoring/grafana/dashboards/devops-infrastructure-monitoring-automated.json) | Genuine dashboard capture with all panels and live series visible |
| [`screenshots/15-grafana/grafana-cpu-memory.png`](screenshots/15-grafana/grafana-cpu-memory.png) | Grafana | Live CPU, memory, uptime, disk, and exporter-health panels | COMPLETED | [Dashboard JSON](../monitoring/grafana/dashboards/devops-infrastructure-monitoring-automated.json) | Genuine dashboard capture; exporter health reads UP in this snapshot |
| [`screenshots/15-grafana/grafana-disk-network.png`](screenshots/15-grafana/grafana-disk-network.png) | Grafana | Live disk, network, and target-health panels | COMPLETED | [Dashboard JSON](../monitoring/grafana/dashboards/devops-infrastructure-monitoring-automated.json) | Genuine full-dashboard capture; target-health table says UP while the exporter-health stat briefly said DOWN |
| `screenshots/16-end-to-end-pipeline/end-to-end-architecture.png` | Architecture | Rendered architecture diagram | PENDING | [`PROJECT_ARCHITECTURE.md`](PROJECT_ARCHITECTURE.md) | Capture rendered Mermaid, not a mockup |
| `screenshots/16-end-to-end-pipeline/end-to-end-pipeline.png` | Code flow | Rendered flow of the real change | PENDING | [`END_TO_END_CODE_FLOW.md`](END_TO_END_CODE_FLOW.md) | Separate Jenkins/local paths are explicit |

## Source-code screenshot gaps

The requested employee model/entity, separate REST controller, service, and repository screenshots are **not applicable**: those classes do not exist. Database access is inline in [`App.java`](../src/main/java/com/devops/App.java). The remaining requested source screenshots (application, tests, POM, Docker, Compose, Actions, Jenkins, sanitizer, Terraform, Ansible, Kubernetes, Helm, Prometheus, and Grafana) are listed with exact file paths in [`screenshots/README.md`](screenshots/README.md) and remain pending capture.

## Execution evidence

| Check | Result | Reference |
|---|---|---|
| Maven | `mvn -B verify`: success; 8 tests passed, 0 failures/errors/skips | [`UNIT_TESTING.md`](code-walkthrough/UNIT_TESTING.md) |
| JaCoCo | 23/66 lines; 2/12 branches covered | [`UNIT_TESTING.md`](code-walkthrough/UNIT_TESTING.md) |
| GitHub Actions | Build, tests/source scans, image scan, and publish jobs passed on `384c01e` | [Run 47642492346](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47642492346) |
| Docker Hub | Current `latest` manifest digest `sha256:0f80a2b37921226405b4a57d6fba9e02e2ad08b84f97d2eca9e9e6e3547a6007`, `linux/amd64` | [Repository](https://hub.docker.com/r/hhmystic/java-devops-app) |
| Terraform | `fmt -check -recursive` and `validate` passed; no plan/apply this task | [`TERRAFORM.md`](code-walkthrough/TERRAFORM.md) |
| Ansible | Local ping, syntax check, and check-mode passed, `changed=0`, `failed=0` | [`ANSIBLE.md`](code-walkthrough/ANSIBLE.md) |
| Helm | Lint/template passed; release deployed 1/1 | [`HELM.md`](code-walkthrough/HELM.md) |
| Kubernetes | Helm API pod 1/1; latest read-only pod listing showed scheduler `CrashLoopBackOff`; Metrics API unavailable | [`KUBERNETES.md`](code-walkthrough/KUBERNETES.md) |
| Prometheus/Grafana | One Node Exporter target up; dashboard has 11 panels | [`MONITORING.md`](code-walkthrough/MONITORING.md) |

## Current capture count

| Requested | Saved PNGs | Pending |
|---:|---:|---:|
| 123 | 6 | 117 |

The six PNGs above are actual browser captures. Other requested source-code and terminal/desktop evidence remains pending; no screenshots have been fabricated. The Python bytecode cache created during syntax validation is temporary and is not part of the deliverables.
