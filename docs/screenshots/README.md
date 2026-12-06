# Screenshot Capture Checklist

No screenshots have been saved into this repository yet. The available Computer Use/browser tools can display genuine screenshots but do not provide a supported way to export those image blocks to a repository path. Do not represent a chat-only capture as a committed file. Every item below is therefore pending until a genuine image is saved.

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
| `employee-repository.png` | `src/main/java/com/devops/App.java` | Pending; database access is direct JDBC in `App` |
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
| `github-actions-success.png` | `04-github-actions` | Main Actions run 47639520500 |
| `jenkins-build.png` | `07-jenkins` | Authenticated `Employee-Management-CI` build; still unverified in this run |
| `jenkins-stage-view.png` | `07-jenkins` | Authenticated Jenkins stage view; still unverified in this run |
| `jenkins-dockerhub-push.png` | `07-jenkins` | Jenkins Docker Hub Push stage; do not expose credentials |
| `dockerhub-published-image.png` | `08-dockerhub` | Public repository tags and digest |
| `trivy-scan-results.png` | `09-trivy-security` | Successful workflow scan steps; no raw secret report |
| `terraform-validation.png` | `10-terraform` | `terraform fmt -check` and `terraform validate` output |
| `terraform-plan.png` | `10-terraform` | A reviewed plan only; do not apply |
| `ansible-execution.png` | `11-ansible` | Successful syntax/check-mode output |
| `kubernetes-nodes.png` | `12-kubernetes` | `kubectl --context kind-devops-lab get nodes` |
| `kubernetes-pods.png` | `12-kubernetes` | Read-only pod status and restart counts |
| `kubernetes-deployments-services.png` | `12-kubernetes` | Read-only deployment/service listing |
| `helm-release.png` | `13-helm` | `helm status devops-api -n devops-helm` |
| `prometheus-targets.png` | `14-prometheus` | Prometheus target page showing Node Exporter `UP` |
| `prometheus-query.png` | `14-prometheus` | A live Node Exporter PromQL result |
| `grafana-datasource.png` | `15-grafana` | Existing datasource health; hide any credentials |
| `grafana-dashboard.png` | `15-grafana` | Automated dashboard |
| `grafana-cpu-memory.png` | `15-grafana` | CPU and memory panels with live series |
| `grafana-disk-network.png` | `15-grafana` | Disk and network panels with live series |
| `end-to-end-architecture.png` | `16-end-to-end-pipeline` | Rendered Mermaid in GitHub or VS Code Markdown Preview |
| `end-to-end-pipeline.png` | `16-end-to-end-pipeline` | Rendered code-flow diagram and stage boundaries |
