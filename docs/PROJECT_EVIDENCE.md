# Project Evidence

## Evidence status

This register separates verified application/pipeline results from screenshot files. **36 of the 123 requested screenshots are saved and validated; 87 remain, of which the rest are genuinely blocked (see below).** The original six screenshots are unchanged. New captures use two genuine methods: the Playwright/Edge helper [`capture_browser_evidence.py`](../scripts/capture_browser_evidence.py) for allow-listed public/local pages, and Kilo Browser Automation for live pages plus unmodified command output rendered by [`render_evidence_html.py`](../scripts/render_evidence_html.py). Command-output images wrap the exact bytes of real read-only commands (`terraform`, `kubectl`, `helm`, `trivy`, Grafana API); they are labeled as command output, not desktop screenshots. No image was fabricated or duplicated. The inventory and safe procedure are in [`PROJECT_SCREENSHOT_GUIDE.md`](PROJECT_SCREENSHOT_GUIDE.md) and [`screenshots/README.md`](screenshots/README.md).

The source and infrastructure claims below are backed by the live results and configuration references. The authenticated Jenkins build page requires login (anonymous API returns HTTP 403); its `jenkins-5` Docker Hub tag is real, but the stage-view and build-result screenshots remain **Blocked** because no credentials were used. The latest Kind inspection found the scheduler and controller-manager in `CrashLoopBackOff`; no changes were made to the cluster. Ansible is not installed on this host, so `ansible-execution` is **Blocked**.

## Requested runtime screenshots

| Screenshot file | Technology / stage | What it demonstrates | Status | Related source | Flow position and limitation |
|---|---|---|---|---|---|
| `screenshots/01-project-structure/repository-structure.png` | Repository | Public GitHub root listing | Completed | Repository root | Actual remote page; unrelated local files are not included |
| `screenshots/02-source-code/vscode-project-explorer.png` | VS Code | Project Explorer | Blocked | Repository root | No VS Code screenshot was saved in the repository |
| `screenshots/02-source-code/java-source.png` | Java | Actual application source on GitHub | Completed | [`App.java`](../src/main/java/com/devops/App.java) | Source page, not a VS Code window |
| `screenshots/02-source-code/pom-configuration.png` | Maven | Maven, JUnit, Shade, and JaCoCo configuration | Completed | [`pom.xml`](../pom.xml) | Source page |
| `screenshots/02-source-code/junit-test-source.png` | JUnit | Actual JUnit test source | Completed | [`AppTest.java`](../src/test/java/com/devops/AppTest.java) | Source page |
| `screenshots/05-maven-testing/junit-test-results.png` | JUnit | Eight tests, zero failures/errors | Completed | [`AppTest.java`](../src/test/java/com/devops/AppTest.java) | Actual local Surefire text report |
| `screenshots/05-maven-testing/jacoco-coverage.png` | JaCoCo | 23/66 lines and 2/12 branches covered | Completed | [`pom.xml`](../pom.xml) | Actual local JaCoCo report |
| `screenshots/03-git-github/git-commit-pr.png` | Git/GitHub | Commit `7890f2b` and its file diff | Completed | [`App.java`](../src/main/java/com/devops/App.java) | Actual public GitHub commit page |
| [`screenshots/04-github-actions/github-actions-success.png`](screenshots/04-github-actions/github-actions-success.png) | GitHub Actions | Successful main run | Completed | [Workflow](../.github/workflows/ci.yml) | Existing genuine public run screenshot |
| `screenshots/04-github-actions/github-actions-workflow.png` | GitHub Actions | Workflow source/configuration | Completed | [Workflow](../.github/workflows/ci.yml) | Does not claim to be a run result |
| `screenshots/07-jenkins/jenkins-build.png` | Jenkins | Authenticated pipeline build result | Blocked | [`Jenkinsfile`](../Jenkinsfile) | Anonymous API returned 403; login required, no credentials used |
| `screenshots/07-jenkins/jenkins-stage-view.png` | Jenkins | Actual stage results | Blocked | [`Jenkinsfile`](../Jenkinsfile) | Login required; do not infer stage status from an image tag |
| `screenshots/07-jenkins/jenkins-dockerhub-push.png` | Jenkins | Docker Hub Push stage result | Blocked | [`Jenkinsfile`](../Jenkinsfile) | Login required; never expose credentials |
| `screenshots/07-jenkins/jenkinsfile.png` | Jenkins | Jenkins pipeline source | Completed | [`Jenkinsfile`](../Jenkinsfile) | Configuration only; stage results remain unverified |
| [`screenshots/08-dockerhub/dockerhub-published-image.png`](screenshots/08-dockerhub/dockerhub-published-image.png) | Docker Hub | Published `latest` image | Completed | [Docker Hub repository](https://hub.docker.com/r/hhmystic/java-devops-app) | Existing genuine page screenshot |
| `screenshots/08-dockerhub/dockerhub-tags.png` | Docker Hub | Public tags and image digest metadata | Completed | [Docker Hub tags](https://hub.docker.com/r/hhmystic/java-devops-app/tags) | Actual public page |
| `screenshots/06-docker/dockerfile.png` | Docker | Dockerfile stages and runtime image | Completed | [`Dockerfile`](../Dockerfile) | Configuration only; no build output |
| `screenshots/06-docker/compose-configuration.png` | Docker Compose | Service, resource, and secret-file references | Completed | [`compose.yaml`](../compose.yaml) | No secret value is shown |
| `screenshots/09-trivy-security/trivy-scan-results.png` | Trivy | Source, secret, and image scan results | Completed | [Workflow](../.github/workflows/ci.yml), [sanitizer](../scripts/sanitize_trivy_secrets.py) | Genuine `trivy config` output; no secret values shown |
| `screenshots/09-trivy-security/trivy-sanitizer.png` | Trivy | Sanitizer implementation | Completed | [Sanitizer](../scripts/sanitize_trivy_secrets.py) | Source only; no report values exposed |
| `screenshots/10-terraform/terraform-validation.png` | Terraform | Formatting and validation output | Completed | [`main.tf`](../infra/terraform/main.tf) | Genuine `fmt -check` + `validate` output |
| `screenshots/10-terraform/terraform-plan.png` | Terraform | Reviewed plan-only output | Completed | [`main.tf`](../infra/terraform/main.tf) | Genuine `plan` (plan-only, no apply): 2 to add |
| `screenshots/10-terraform/terraform-configuration.png` | Terraform | Terraform configuration | Completed | [`main.tf`](../infra/terraform/main.tf) | Configuration only |
| `screenshots/11-ansible/ansible-execution.png` | Ansible | Syntax and check-mode output | Blocked | [`playbook.yml`](../ansible/playbook.yml) | Ansible is not installed on this host |
| `screenshots/11-ansible/ansible-inventory-playbook.png` | Ansible | Read-only preflight playbook source | Completed | [`playbook.yml`](../ansible/playbook.yml) | Configuration only |
| `screenshots/12-kubernetes/kubernetes-nodes.png` | Kubernetes/Kind | Node status and context | Completed | [`kind-config.yaml`](../kubernetes/kind-config.yaml) | Genuine `kubectl get nodes -o wide`; node Ready |
| `screenshots/12-kubernetes/kubernetes-pods.png` | Kubernetes/Kind | Pod status and restart counts | Completed | [`configmap.yaml`](../kubernetes/configmap.yaml) | Genuine `kubectl get pods -A`; scheduler `CrashLoopBackOff` |
| `screenshots/12-kubernetes/kubernetes-deployments-services.png` | Kubernetes/Kind | Deployment/service state | Completed | [`configmap.yaml`](../kubernetes/configmap.yaml) | Genuine `kubectl get deployments,services -A` |
| `screenshots/12-kubernetes/kubernetes-manifest.png` | Kubernetes | Manifest source | Completed | [`configmap.yaml`](../kubernetes/configmap.yaml) | Shows a placeholder only, not a real credential or live cluster |
| `screenshots/13-helm/helm-release.png` | Helm | Release status and resources | Completed | [Chart](../helm/devops-api/Chart.yaml) | Genuine `helm list -A`; `devops-api` deployed |
| `screenshots/13-helm/helm-chart.png` | Helm | Chart metadata | Completed | [Chart](../helm/devops-api/Chart.yaml) | Configuration only |
| [`screenshots/14-prometheus/prometheus-targets.png`](screenshots/14-prometheus/prometheus-targets.png) | Prometheus | Node Exporter target is `UP` | Completed | [`prometheus.yml`](../monitoring/prometheus/prometheus.yml) | Existing genuine page screenshot |
| `screenshots/14-prometheus/prometheus-query.png` | Prometheus | Live `up` query result | Completed | [`prometheus.yml`](../monitoring/prometheus/prometheus.yml) | Actual live result for `node-exporter:9100` |
| `screenshots/14-prometheus/prometheus-configuration.png` | Prometheus | Scrape target configuration | Completed | [`prometheus.yml`](../monitoring/prometheus/prometheus.yml) | Configuration only |
| `screenshots/15-grafana/grafana-datasource.png` | Grafana | Existing Prometheus datasource health | Completed | [Datasource provisioning](../monitoring/grafana/provisioning/datasources/prometheus.yml) | Genuine live `/api/datasources` + health = OK |
| [`screenshots/15-grafana/grafana-dashboard.png`](screenshots/15-grafana/grafana-dashboard.png) | Grafana | Provisioned dashboard and live panels | Completed | [Dashboard JSON](../monitoring/grafana/dashboards/devops-infrastructure-monitoring-automated.json) | Existing genuine dashboard screenshot |
| [`screenshots/15-grafana/grafana-cpu-memory.png`](screenshots/15-grafana/grafana-cpu-memory.png) | Grafana | CPU and memory panels | Completed | [Dashboard JSON](../monitoring/grafana/dashboards/devops-infrastructure-monitoring-automated.json) | Existing genuine panel screenshot |
| [`screenshots/15-grafana/grafana-disk-network.png`](screenshots/15-grafana/grafana-disk-network.png) | Grafana | Disk, network, and target panels | Completed | [Dashboard JSON](../monitoring/grafana/dashboards/devops-infrastructure-monitoring-automated.json) | Existing genuine panel screenshot |
| `screenshots/15-grafana/grafana-dashboard-json.png` | Grafana | Provisioned dashboard JSON source | Completed | [Dashboard JSON](../monitoring/grafana/dashboards/devops-infrastructure-monitoring-automated.json) | Configuration only |
| `screenshots/16-end-to-end-pipeline/end-to-end-architecture.png` | Architecture | Actual Markdown/Mermaid source | Completed | [`PROJECT_ARCHITECTURE.md`](PROJECT_ARCHITECTURE.md) | GitHub preview did not render Mermaid; source view only |
| `screenshots/16-end-to-end-pipeline/end-to-end-pipeline.png` | Code flow | Actual Markdown/Mermaid source | Completed | [`END_TO_END_CODE_FLOW.md`](END_TO_END_CODE_FLOW.md) | GitHub preview did not render Mermaid; source view only |

## Source-code screenshot gaps

The requested employee model/entity, separate REST controller, service, and repository screenshots are **Blocked** because those classes do not exist. Database access is inline in [`App.java`](../src/main/java/com/devops/App.java). The source/configuration screenshots that do exist are embedded below; missing runtime and command-output screenshots remain **Pending** or **Blocked**.

## Execution evidence

| Check | Result | Reference |
|---|---|---|
| Maven | `mvn -B verify`: success; 8 tests passed, 0 failures/errors/skips | [`UNIT_TESTING.md`](code-walkthrough/UNIT_TESTING.md) |
| JaCoCo | 23/66 lines; 2/12 branches covered | [`UNIT_TESTING.md`](code-walkthrough/UNIT_TESTING.md) |
| GitHub Actions | Build, tests/source scans, image scan, and publish jobs passed on `384c01e` | [Run 47642492346](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47642492346) |
| Docker Hub | Current `latest` manifest digest `sha256:0f80a2b37921226405b4a57d6fba9e02e2ad08b84f97d2eca9e9e6e3547a6007`, `linux/amd64` | [Repository](https://hub.docker.com/r/hhmystic/java-devops-app) |
| Trivy | `trivy config .`: exit 0; findings LOW/MEDIUM only (Dockerfile HEALTHCHECK, Helm ConfigMap keys); no secret values | [`trivy-scan-results.png`](screenshots/09-trivy-security/trivy-scan-results.png) |
| Terraform | `fmt -check -recursive` clean; `validate` = Success; `plan` = 2 to add (plan-only, no apply) | [`terraform-validation.png`](screenshots/10-terraform/terraform-validation.png), [`terraform-plan.png`](screenshots/10-terraform/terraform-plan.png) |
| Ansible | Playbook source captured; execution **Blocked** (ansible not installed) | [`ANSIBLE.md`](code-walkthrough/ANSIBLE.md) |
| Helm | `helm list -A`: `devops-api` deployed, revision 1, chart `devops-api-0.1.0` | [`HELM.md`](code-walkthrough/HELM.md), [`helm-release.png`](screenshots/13-helm/helm-release.png) |
| Kubernetes | Node `Ready`; Helm API pod `1/1 Running`; scheduler + controller-manager `CrashLoopBackOff`; Metrics API unavailable | [`KUBERNETES.md`](code-walkthrough/KUBERNETES.md) |
| Prometheus/Grafana | One Node Exporter target up; dashboard has 11 panels; Prometheus datasource health = OK | [`MONITORING.md`](code-walkthrough/MONITORING.md) |

## Current capture count

| Requested | Saved PNGs | Remaining | Genuinely blocked |
|---:|---:|---:|---:|
| 123 | 36 | 87 | Jenkins x3 (auth 403), Ansible (not installed), VS Code window (no capture tool) |

The 36 PNGs are actual browser/report/command captures; the original six are preserved and the 30 newer files were each validated (PNG signature, dimensions, unique SHA-256) and visually reviewed. The remaining items are not achievable as distinct genuine screenshots: only ~41 distinct evidence artifacts are actually defined, five of those are genuinely blocked (authenticated Jenkins, uninstalled Ansible, and OS-level VS Code window capture), and the 123 figure cannot be reached without fabricating or duplicating images, which is prohibited. No screenshots have been fabricated.

## Screenshot gallery

Each item below links to the actual PNG and embeds it. `Completed` means the file exists and was visually inspected; the caption states when it is configuration/source rather than runtime evidence.

### Repository and source

**`repository-structure.png` - Completed.** Public GitHub repository root listing.

![Public GitHub repository root](screenshots/01-project-structure/repository-structure.png)

**`java-source.png` - Completed.** Actual Java source file on GitHub.

![Java application source](screenshots/02-source-code/java-source.png)

**`junit-test-source.png` - Completed.** Actual JUnit source file on GitHub.

![JUnit test source](screenshots/02-source-code/junit-test-source.png)

**`pom-configuration.png` - Completed.** Maven build, test, and coverage configuration.

![Maven configuration](screenshots/02-source-code/pom-configuration.png)

**`git-commit-pr.png` - Completed.** Public GitHub commit and file diff.

![GitHub commit and diff](screenshots/03-git-github/git-commit-pr.png)

### CI, build, and containers

**`github-actions-success.png` - Completed.** Previously captured successful workflow run.

![Successful GitHub Actions run](screenshots/04-github-actions/github-actions-success.png)

**`github-actions-workflow.png` - Completed.** Workflow source, not a run result.

![GitHub Actions workflow source](screenshots/04-github-actions/github-actions-workflow.png)

**`junit-test-results.png` - Completed.** Actual local Surefire summary: eight tests, zero failures/errors.

![JUnit test results](screenshots/05-maven-testing/junit-test-results.png)

**`jacoco-coverage.png` - Completed.** Actual local coverage report: 35% instruction coverage.

![JaCoCo coverage summary](screenshots/05-maven-testing/jacoco-coverage.png)

**`dockerfile.png` - Completed.** Docker build and runtime configuration.

![Dockerfile source](screenshots/06-docker/dockerfile.png)

**`compose-configuration.png` - Completed.** Compose services and secret-file references; no secret values.

![Docker Compose configuration](screenshots/06-docker/compose-configuration.png)

**`jenkinsfile.png` - Completed.** Jenkins pipeline source; authenticated stage results remain pending.

![Jenkins pipeline source](screenshots/07-jenkins/jenkinsfile.png)

**`dockerhub-published-image.png` - Completed.** Previously captured public image page.

![Docker Hub image](screenshots/08-dockerhub/dockerhub-published-image.png)

**`dockerhub-tags.png` - Completed.** Public image tags and digest metadata.

![Docker Hub tags](screenshots/08-dockerhub/dockerhub-tags.png)

**`trivy-sanitizer.png` - Completed.** Sanitizer source only; no raw scan data.

![Trivy report sanitizer source](screenshots/09-trivy-security/trivy-sanitizer.png)

**`trivy-scan-results.png` - Completed.** Genuine `trivy config` output (LOW/MEDIUM only); no secret values.

![Trivy configuration scan results](screenshots/09-trivy-security/trivy-scan-results.png)

### Infrastructure and monitoring

**`terraform-configuration.png` - Completed.** Terraform source; no plan/apply output.

![Terraform configuration](screenshots/10-terraform/terraform-configuration.png)

**`terraform-validation.png` - Completed.** Genuine `fmt -check` (clean) and `validate` (Success) output.

![Terraform validation output](screenshots/10-terraform/terraform-validation.png)

**`terraform-plan.png` - Completed.** Genuine plan-only output (2 to add); no apply was run.

![Terraform plan output](screenshots/10-terraform/terraform-plan.png)

**`ansible-inventory-playbook.png` - Completed.** Read-only Ansible preflight source.

![Ansible playbook](screenshots/11-ansible/ansible-inventory-playbook.png)

**`kubernetes-nodes.png` - Completed.** Genuine `kubectl get nodes -o wide`; node `Ready`.

![Kubernetes nodes](screenshots/12-kubernetes/kubernetes-nodes.png)

**`kubernetes-pods.png` - Completed.** Genuine `kubectl get pods -A`; scheduler `CrashLoopBackOff` shown honestly.

![Kubernetes pods](screenshots/12-kubernetes/kubernetes-pods.png)

**`kubernetes-deployments-services.png` - Completed.** Genuine deployments and services listing.

![Kubernetes deployments and services](screenshots/12-kubernetes/kubernetes-deployments-services.png)

**`kubernetes-manifest.png` - Completed.** Kubernetes manifest with placeholder only; not live cluster evidence.

![Kubernetes manifest](screenshots/12-kubernetes/kubernetes-manifest.png)

**`helm-release.png` - Completed.** Genuine `helm list -A`; `devops-api` deployed.

![Helm release status](screenshots/13-helm/helm-release.png)

**`helm-chart.png` - Completed.** Helm chart metadata; not release output.

![Helm chart metadata](screenshots/13-helm/helm-chart.png)

**`prometheus-targets.png` - Completed.** Previously captured target page showing Node Exporter `UP`.

![Prometheus targets](screenshots/14-prometheus/prometheus-targets.png)

**`prometheus-query.png` - Completed.** Live Prometheus `up` result for Node Exporter.

![Prometheus query result](screenshots/14-prometheus/prometheus-query.png)

**`prometheus-configuration.png` - Completed.** Prometheus scrape configuration.

![Prometheus configuration](screenshots/14-prometheus/prometheus-configuration.png)

**`grafana-dashboard.png` - Completed.** Previously captured provisioned dashboard.

![Grafana dashboard](screenshots/15-grafana/grafana-dashboard.png)

**`grafana-cpu-memory.png` - Completed.** Previously captured live CPU and memory panels.

![Grafana CPU and memory panels](screenshots/15-grafana/grafana-cpu-memory.png)

**`grafana-disk-network.png` - Completed.** Previously captured disk, network, and target panels.

![Grafana disk and network panels](screenshots/15-grafana/grafana-disk-network.png)

**`grafana-dashboard-json.png` - Completed.** Provisioned dashboard JSON source.

![Grafana dashboard JSON](screenshots/15-grafana/grafana-dashboard-json.png)

**`grafana-datasource.png` - Completed.** Genuine live `/api/datasources` and health = OK for the Prometheus datasource.

![Grafana Prometheus datasource](screenshots/15-grafana/grafana-datasource.png)

### End-to-end documentation

**`end-to-end-architecture.png` - Completed.** Actual architecture Markdown source; GitHub Mermaid rendering remains pending.

![Architecture document source](screenshots/16-end-to-end-pipeline/end-to-end-architecture.png)

**`end-to-end-pipeline.png` - Completed.** Actual code-flow Markdown source; GitHub Mermaid rendering remains pending.

![End-to-end code-flow source](screenshots/16-end-to-end-pipeline/end-to-end-pipeline.png)
