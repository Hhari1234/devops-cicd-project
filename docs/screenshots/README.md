# Screenshot Capture Checklist

Six genuine browser screenshots have been saved and visually verified; the other 117 requested images remain pending. A local Playwright helper uses the installed Edge browser for allow-listed, unauthenticated pages and writes real PNG captures into the matching folders. Terminal and desktop captures are still pending because the available Computer Use interface cannot export screenshot images into repository files. The higher-level inventory is in [`../PROJECT_SCREENSHOT_GUIDE.md`](../PROJECT_SCREENSHOT_GUIDE.md) and the evidence register is in [`../PROJECT_EVIDENCE.md`](../PROJECT_EVIDENCE.md).

## Safe capture procedure

1. Open the named file in VS Code with `Ctrl+P`, or open the stated application page.
2. Close or hide unrelated tabs, terminals, and panels. Never show `.env`, `.env.neon`, `secrets/`, credential values, private keys, or raw Trivy secret reports.
3. Capture the actual application window with Windows Snipping Tool or `Win+Shift+S`.
4. Save a reasonably compressed PNG using the exact path in the checklist. Create the named folder if needed.
5. After the image exists, add a relative Markdown image reference to [`PROJECT_EVIDENCE.md`](../PROJECT_EVIDENCE.md).
6. Verify the image is readable, contains no secrets, and is included in `git status` before committing.

## Pending source-code captures

| Intended file | Open in VS Code | Status / note |
|---|---|---|
| `app-main-class.png` | `src/main/java/com/devops/App.java` | Pending; the application is one class |
| `employee-model.png` | Not present | N/A - no employee model/entity class exists |
| `employee-rest-controller.png` | Not present | N/A - no separate REST controller exists |
| `employee-service.png` | Not present | N/A - no service layer exists |
| `employee-repository.png` | Not present | N/A - no repository class; database access is direct JDBC in `App` |
| `pom-configuration.png` | `pom.xml` | Pending |
| `junit-test-source.png` | `src/test/java/com/devops/AppTest.java` | Pending |
| `jacoco-configuration.png` | `pom.xml` | Pending |
| `dockerfile.png` | `Dockerfile` | Pending |
| `compose-configuration.png` | `compose.yaml` | Pending; do not open secret files |
| `github-actions-workflow.png` | `.github/workflows/ci.yml` | Pending |
| `jenkinsfile.png` | `Jenkinsfile` | Pending |
| `trivy-sanitizer.png` | `scripts/sanitize_trivy_secrets.py` | Pending; show only the allowlist logic |
| `terraform-configuration.png` | `infra/terraform/main.tf` | Pending |
| `ansible-inventory-playbook.png` | `ansible/inventory.ini` and `ansible/playbook.yml` | Pending |
| `kubernetes-manifest.png` | `kubernetes/configmap.yaml` | Pending; placeholder only |
| `helm-chart.png` | `helm/devops-api/Chart.yaml` and `values.yaml` | Pending; never replace the placeholder with a real password |
| `prometheus-configuration.png` | `monitoring/prometheus/prometheus.yml` | Pending |
| `grafana-dashboard-json.png` | `monitoring/grafana/dashboards/devops-infrastructure-monitoring-automated.json` | Pending |

## Pending runtime captures

| Save as | Folder | Capture from |
|---|---|---|
| `repository-structure.png` | `01-project-structure` | VS Code Explorer at repository root |
| `vscode-project-explorer.png` | `02-source-code` | VS Code Explorer with only tracked project paths visible |
| `java-source.png` | `02-source-code` | `App.java` and its actual code |
| `pom-configuration.png` | `02-source-code` | `pom.xml` |
| `junit-test-results.png` | `05-maven-testing` | Maven output showing 8 tests and zero failures |
| `jacoco-coverage.png` | `05-maven-testing` | `target/site/jacoco/index.html` |
| `git-commit-pr.png` | `03-git-github` | Existing commit `7890f2b` and PR #15 |
| [`github-actions-success.png`](04-github-actions/github-actions-success.png) | `04-github-actions` | COMPLETED - public main run 47642492346 |
| `jenkins-build.png` | `07-jenkins` | Authenticated `Employee-Management-CI` build; still unverified in this run |
| `jenkins-stage-view.png` | `07-jenkins` | Authenticated Jenkins stage view; still unverified in this run |
| `jenkins-dockerhub-push.png` | `07-jenkins` | Jenkins Docker Hub Push stage; do not expose credentials |
| [`dockerhub-published-image.png`](08-dockerhub/dockerhub-published-image.png) | `08-dockerhub` | COMPLETED - public image page and latest tag |
| `trivy-scan-results.png` | `09-trivy-security` | Successful workflow scan steps; no raw secret report |
| `terraform-validation.png` | `10-terraform` | `terraform fmt -check` and `terraform validate` output |
| `terraform-plan.png` | `10-terraform` | A reviewed plan only; do not apply |
| `ansible-execution.png` | `11-ansible` | Successful syntax/check-mode output |
| `kubernetes-nodes.png` | `12-kubernetes` | `kubectl --context kind-devops-lab get nodes` |
| `kubernetes-pods.png` | `12-kubernetes` | Read-only pod status and restart counts |
| `kubernetes-deployments-services.png` | `12-kubernetes` | Read-only deployment/service listing |
| `helm-release.png` | `13-helm` | `helm status devops-api -n devops-helm` |
| [`prometheus-targets.png`](14-prometheus/prometheus-targets.png) | `14-prometheus` | COMPLETED - Prometheus target page shows Node Exporter `UP` |
| `prometheus-query.png` | `14-prometheus` | A live Node Exporter PromQL result |
| `grafana-datasource.png` | `15-grafana` | Existing datasource health; hide any credentials |
| [`grafana-dashboard.png`](15-grafana/grafana-dashboard.png) | `15-grafana` | COMPLETED - full automated dashboard with live series |
| [`grafana-cpu-memory.png`](15-grafana/grafana-cpu-memory.png) | `15-grafana` | COMPLETED - CPU and memory with live series |
| [`grafana-disk-network.png`](15-grafana/grafana-disk-network.png) | `15-grafana` | COMPLETED - disk, network, and target table; exporter-health stat briefly disagreed with the UP target row |
| `end-to-end-architecture.png` | `16-end-to-end-pipeline` | Rendered Mermaid in GitHub or VS Code Markdown Preview |
| `end-to-end-pipeline.png` | `16-end-to-end-pipeline` | Rendered code-flow diagram and stage boundaries |
