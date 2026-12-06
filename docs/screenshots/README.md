# Screenshot Capture Checklist

36 genuine PNG screenshots have been saved and validated; the remaining requested items are genuinely blocked. Captures use the Edge/Playwright helper [`capture_browser_evidence.py`](../../scripts/capture_browser_evidence.py) and Kilo Browser Automation, plus unmodified command output rendered by [`render_evidence_html.py`](../../scripts/render_evidence_html.py) (Terraform, Kubernetes, Helm, Trivy, Grafana API). The original six screenshots remain unchanged. Blocked classes: authenticated Jenkins (anonymous API 403, no credentials used), Ansible execution (ansible not installed), and an OS-level VS Code window (no capture tool). The full embedded gallery is in [`../PROJECT_EVIDENCE.md`](../PROJECT_EVIDENCE.md); the inventory is in [`../PROJECT_SCREENSHOT_GUIDE.md`](../PROJECT_SCREENSHOT_GUIDE.md).

## Safe capture procedure

1. Open the named file in VS Code with `Ctrl+P`, or open the stated application page.
2. Close or hide unrelated tabs, terminals, and panels. Never show `.env`, `.env.neon`, `secrets/`, credential values, private keys, or raw Trivy secret reports.
3. Capture the actual application window with Windows Snipping Tool or `Win+Shift+S`.
4. Save a reasonably compressed PNG using the exact path in the checklist. Create the named folder if needed.
5. After the image exists, add a relative Markdown image reference to [`PROJECT_EVIDENCE.md`](../PROJECT_EVIDENCE.md).
6. Verify the image is readable, contains no secrets, and is included in `git status` before committing.

## Source/configuration capture status

| Intended file | Screenshot | Status / note |
|---|---|---|
| `src/main/java/com/devops/App.java` | `02-source-code/java-source.png` | Completed - GitHub source view; VS Code view is blocked |
| Employee model/entity | None | Blocked - no such class exists |
| Separate REST controller | None | Blocked - no such class exists |
| Service layer | None | Blocked - no such class exists |
| Repository class | None | Blocked - no such class exists; JDBC is in `App` |
| `pom.xml` | `02-source-code/pom-configuration.png` | Completed |
| `src/test/java/com/devops/AppTest.java` | `02-source-code/junit-test-source.png` | Completed |
| JaCoCo report | `05-maven-testing/jacoco-coverage.png` | Completed |
| `Dockerfile` | `06-docker/dockerfile.png` | Completed |
| `compose.yaml` | `06-docker/compose-configuration.png` | Completed - no secret values shown |
| `.github/workflows/ci.yml` | `04-github-actions/github-actions-workflow.png` | Completed |
| `Jenkinsfile` | `07-jenkins/jenkinsfile.png` | Completed - source only |
| `scripts/sanitize_trivy_secrets.py` | `09-trivy-security/trivy-sanitizer.png` | Completed - source only |
| `infra/terraform/main.tf` | `10-terraform/terraform-configuration.png` | Completed - source only |
| `ansible/playbook.yml` | `11-ansible/ansible-inventory-playbook.png` | Completed - inventory content is not shown |
| `kubernetes/configmap.yaml` | `12-kubernetes/kubernetes-manifest.png` | Completed - placeholder only |
| `helm/devops-api/Chart.yaml` | `13-helm/helm-chart.png` | Completed - chart metadata only |
| `monitoring/prometheus/prometheus.yml` | `14-prometheus/prometheus-configuration.png` | Completed |
| Grafana dashboard JSON | `15-grafana/grafana-dashboard-json.png` | Completed |

## Pending runtime captures

| Save as | Folder | Capture from |
|---|---|---|
| `repository-structure.png` | `01-project-structure` | Completed - public GitHub root listing |
| `vscode-project-explorer.png` | `02-source-code` | Blocked - no repository PNG saved |
| `java-source.png` | `02-source-code` | Completed - GitHub source view, not VS Code |
| `pom-configuration.png` | `02-source-code` | Completed - Maven config |
| `junit-test-results.png` | `05-maven-testing` | Completed - actual Surefire report |
| `jacoco-coverage.png` | `05-maven-testing` | Completed - actual JaCoCo report |
| `git-commit-pr.png` | `03-git-github` | Completed - public commit and diff |
| [`github-actions-success.png`](04-github-actions/github-actions-success.png) | `04-github-actions` | Completed - public successful run |
| `jenkins-build.png` | `07-jenkins` | Blocked - anonymous API 403, login required |
| `jenkins-stage-view.png` | `07-jenkins` | Blocked - login required |
| `jenkins-dockerhub-push.png` | `07-jenkins` | Blocked - login required; never expose credentials |
| [`dockerhub-published-image.png`](08-dockerhub/dockerhub-published-image.png) | `08-dockerhub` | Completed - public image page |
| `dockerhub-tags.png` | `08-dockerhub` | Completed - public tag and digest listing |
| [`trivy-scan-results.png`](09-trivy-security/trivy-scan-results.png) | `09-trivy-security` | Completed - genuine `trivy config`, no secret values |
| [`terraform-validation.png`](10-terraform/terraform-validation.png) | `10-terraform` | Completed - genuine `fmt`/`validate` output |
| [`terraform-plan.png`](10-terraform/terraform-plan.png) | `10-terraform` | Completed - genuine plan-only output |
| `ansible-execution.png` | `11-ansible` | Blocked - ansible not installed |
| [`kubernetes-nodes.png`](12-kubernetes/kubernetes-nodes.png) | `12-kubernetes` | Completed - genuine read-only output |
| [`kubernetes-pods.png`](12-kubernetes/kubernetes-pods.png) | `12-kubernetes` | Completed - genuine read-only output |
| [`kubernetes-deployments-services.png`](12-kubernetes/kubernetes-deployments-services.png) | `12-kubernetes` | Completed - genuine read-only output |
| [`helm-release.png`](13-helm/helm-release.png) | `13-helm` | Completed - genuine `helm list` |
| [`prometheus-targets.png`](14-prometheus/prometheus-targets.png) | `14-prometheus` | Completed - target is `UP` |
| `prometheus-query.png` | `14-prometheus` | Completed - live `up` query |
| [`grafana-datasource.png`](15-grafana/grafana-datasource.png) | `15-grafana` | Completed - genuine datasource API, health OK |
| [`grafana-dashboard.png`](15-grafana/grafana-dashboard.png) | `15-grafana` | Completed - live dashboard |
| [`grafana-cpu-memory.png`](15-grafana/grafana-cpu-memory.png) | `15-grafana` | Completed - live CPU and memory |
| [`grafana-disk-network.png`](15-grafana/grafana-disk-network.png) | `15-grafana` | Completed - disk, network, and targets |
| `end-to-end-architecture.png` | `16-end-to-end-pipeline` | Completed - source view; Mermaid render pending |
| `end-to-end-pipeline.png` | `16-end-to-end-pipeline` | Completed - source view; Mermaid render pending |
