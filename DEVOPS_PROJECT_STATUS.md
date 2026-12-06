# DevOps Project Status

Audit date: 2026-12-06

## Executive Summary

The local Employee Management API, source CI, Docker, security, Terraform,
Ansible, Kind/Helm, and monitoring labs are substantially implemented and have
safe verification evidence. The Jenkins SSH agent is online with pinned
host-key verification. PR #18 merged the standalone Trivy secret-report
sanitizer and the separated secret-scan stage; no Jenkins build has run
against that fix. The main-branch GitHub Actions workflow has since published
the scanned image to Docker Hub. Current follow-up work is on
`feature/devops-publish-iac-k8s`; it adds Jenkins publishing, a plan-only
Kind namespace, and read-only Ansible preflight checks.

The Kind application is available through Helm, but the control plane remains
unstable under its unchanged resource cap. The existing monitoring stack was
preserved while an automated Grafana infrastructure dashboard was added;
no Terraform apply, Kubernetes deployment, production changes, or
database/volume changes have been made. Jenkins still needs a Docker Hub
credential before its new publishing stage can run.

## Final Verification Matrix

| Component | Status | Evidence |
|---|---|---|
| Java/Maven | PASS | Java 21.0.13.1; Windows Maven 3.10.0; `mvn -B clean verify` succeeded locally and in the isolated agent-equivalent run. |
| JUnit | PASS | 8 tests, 0 failures, 0 errors, 0 skipped. |
| JaCoCo | PASS | HTML/XML report generated; line coverage 23/66 (34.8%), branch coverage 2/12 (16.7%). |
| Git/GitHub | PARTIAL | PRs #17 and #18 are merged. Current work is isolated on `feature/devops-publish-iac-k8s`; no direct main push. |
| GitHub Actions | PASS | Main run [47631449808](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47631449808) passed the image build, scan, and Docker Hub publish. |
| Jenkins controller | PASS | Jenkins 2.580.3 UI accessible at `http://localhost:8085`; controller container running. |
| Jenkins agent | PASS | Jenkins node log reports host-key match, successful SSH authentication, remoting channel started, agent online. |
| Jenkins pipeline | PARTIAL | Build #3 failed in Trivy Filesystem Scan with `IndentationError`; merged PR #18 fixed it. The current feature branch adds Docker Hub publishing, but no Jenkins build has verified the merged sanitizer or the new stage. |
| Docker | PASS | Docker 29.5.3; image build succeeded; isolated API returned HTTP 200 on `/` and `/db`; Compose config validation passed. |
| Docker Hub | PASS / JENKINS PENDING | GitHub Actions pushed the `latest` and commit-SHA tags. Jenkins publishing needs the missing `dockerhub-credentials` entry. |
| PostgreSQL | PASS | Existing Compose PostgreSQL healthy; prior read-only query returned 2 employee rows. Existing data volume preserved. |
| Neon | PARTIAL | Existing production integration is documented; credentials were not accessed, so no direct Neon connection test was made. |
| Vercel | PASS | Existing production `/` and `/db` endpoints returned HTTP 200 in the latest application audit. No production changes were made. |
| Trivy | PASS | Repository, sanitized secret, and OS-image scans completed with no HIGH/CRITICAL findings at scan time. Java DB download was skipped for image scanning due to its large first-time download. |
| Terraform | PASS / PLAN ONLY | Terraform 1.17.2 `fmt -check`, `validate`, and plan passed with the Kubernetes provider locked at 2.38.0; plan: 2 add, 0 change, 0 destroy. No apply. |
| Ansible | PASS | Ubuntu WSL Ansible Core 2.20.1 syntax and safe default check-mode passed; `changed=0`, `failed=0`, `unreachable=0`. Kind inspection remains opt-in because WSL has only the `docker-desktop` context. |
| AWS/LocalStack | PARTIAL | AWS CLI 2.43.3 offline skeleton exercises only; no AWS API calls/resources. LocalStack not installed because its startup needs an auth token. |
| Kubernetes/Kind | PARTIAL | Node Ready and `/readyz` passed, but the latest check showed 4 API server, 19 controller-manager, 18 scheduler, and 8 application-pod restarts. Metrics API unavailable; no deployment performed. |
| Helm | PARTIAL | `devops-api` is deployed; root returned HTTP 200 through a temporary loopback port-forward, while `/db` did not return a usable response. No PostgreSQL runs in Kind. |
| Prometheus | PASS | `http://localhost:19090/-/healthy` returned HTTP 200; Node Exporter target reported `up`. |
| Grafana | PASS | Health and existing Prometheus datasource checks passed; the automated infrastructure dashboard loaded with live data through the existing file provider. The manually created dashboard remains intact. |

## Git and Review Boundaries

- Current branch `feature/devops-publish-iac-k8s` is based on `origin/main`
  at `c9655a4`.
- Keep all implementation and documentation on this feature branch and open
  a pull request to `main`; do not push directly to `main`.
- Do not merge the pull request without the user's explicit approval.
- Preserve the pre-existing untracked `DevOps_VSCode_Audit.txt` and
  `oracleJdk-27/`; neither belongs in the project change.
- `.env`, `.env.neon`, and `secrets/` are ignored local paths. They were not
  read or changed and must not be staged.

## Application, Database, and Production

- Java API: Java 21, Maven, JUnit 5, JaCoCo, and PostgreSQL JDBC.
- `mvn -B clean verify`: BUILD SUCCESS, 8 tests passed.
- Dockerfile build and isolated local API smoke test succeeded. Root and
  read-only database endpoint returned HTTP 200; database row count remained
  2.
- Existing `compose-postgres` is healthy and retains its named volume.
- Existing `compose-java-api` remains stopped because its pre-existing
  Docker Desktop/WSL secret bind-mount source is stale. It was not recreated.
- Production Vercel endpoints previously returned HTTP 200. No production
  deployment or database writes were performed.
- Neon credentials were deliberately not read, and direct Neon access was
  not attempted.

## Jenkins

- Controller: `jenkins-lab`, version 2.580.3, host port 8085, existing
  `jenkins-data` volume preserved.
- Agent: `jenkins-docker-agent`, host SSH port 2222, existing
  `jenkins-docker-agent-data` volume preserved.
- The saved `docker-agent` node uses credential ID `jenkins-agent-key`,
  remote root `/home/jenkins/agent`, and **Manually provided key**
  verification. Its saved public key is correctly separated and matches the
  running container.
- Host-key fingerprint:
  `SHA256:/6LkITtpTko/04MsJa7dio9uSZjwYacTWrAHE2n9kvI`.
- The current node log records successful host-key verification,
  authentication, and agent startup through `host.docker.internal:2222`.
- `Employee-Management-CI` is already configured for Pipeline from SCM:
  `https://github.com/Hhari1234/devops-cicd-project.git`, branch `*/main`,
  script `Jenkinsfile`.
- Build #2 checked out commit
  `9cd3e60422262fb4f5c206bc113ba4306b149af7` and failed because the
  repository root had no `Jenkinsfile`; PR #17 later added it to `main`.
- Build #3 reached the Trivy Filesystem Scan stage, then failed on the
  indentation-sensitive inline Python sanitizer. Merged PR #18 replaced it
  with `scripts/sanitize_trivy_secrets.py` and separated the secret scan.
- Pipeline/JUnit plugins are installed; HTML Publisher and JaCoCo publisher
  plugins are not. JUnit uses the installed plugin; JaCoCo reports are
  archived as HTML/XML files.
- An isolated agent-equivalent run passed Java/Maven preflight,
  `mvn -B clean verify`, JUnit, JaCoCo, package, and Docker build. The PR #18
  sanitizer passed syntax, synthetic-secret, and isolated Trivy checks. The
  Jenkinsfile linter endpoint requires authentication; the updated pipeline
  has not run in Jenkins. Current feature-branch work adds a Docker Hub push
  stage using `dockerhub-credentials`; that credential is not configured in
  Jenkins and must be added before the stage can run.
- GitHub Actions run 47628331139 on PR #17 completed successfully for build,
  tests, source vulnerability/misconfiguration scan, secret scan, report
  sanitization, and artifact upload. The Docker Hub job did not run on the PR.
- PR #18 run 47630909392 also passed build, tests, source and secret scans,
  sanitizer, and artifact upload. Its main-only Docker job was skipped; this
  did not run the Jenkins pipeline or publish an image.

## Security

- Trivy 0.77.0 source/configuration, sanitized secret, and OS-image checks
  completed without HIGH/CRITICAL findings at the configured threshold.
- The GitHub Actions workflow writes the raw secret report only to the
  ephemeral runner, sanitizes it before artifact upload, and removes the raw
  file. The sanitizer and workflow passed the PR run above.
- Local filesystem scans exclude `.env`, `.env.neon`, `secrets/`, `.git`,
  `target/`, and the unrelated `oracleJdk-27/` tree.
- Jenkins stores only a sanitized secret-scan report. The initial Java
  vulnerability database download was approximately 965 MiB; image scanning
  was limited to OS packages, while Maven project files were scanned for
  dependency findings.
- No private keys, credentials, database strings, or secret values are
  included in the repository documentation.

## Infrastructure and Operations

### Terraform and Ansible

- Terraform retains its local `terraform_data` example and adds the
  Kubernetes provider, locked at 2.38.0, to plan an isolated
  `devops-iac-lab` namespace in `kind-devops-lab`. Formatting and validation
  passed; plan: 2 add, 0 change, 0 destroy. No apply/destroy.
- Ubuntu 26.04 WSL Ansible preflight checks project files and local tool
  availability. Syntax and safe default check-mode passed with
  `changed=0`, `failed=0`, `unreachable=0`. Kind inspection is opt-in because
  WSL currently exposes only the `docker-desktop` context. Host-change
  examples remain guarded by `apply_demo_changes: false`.

### Kind and Helm

- Kind cluster `devops-lab`, Kubernetes v1.34.3, stays within the 2 CPU /
  2 GiB resource cap. The existing Docker Desktop Kubernetes context was not
  changed.
- At the latest check, the node was Ready and API `/readyz` passed, but the
  control plane reported 4 API server, 19 controller-manager, and 18
  scheduler restarts; the app pod reported 8. The Metrics API is unavailable.
- Helm `devops-api` remains deployed in `devops-helm`; its root returned HTTP
  200 through a temporary port-forward, while `/db` did not return a usable
  response. The duplicate raw deployment is 0 replicas. No PostgreSQL was
  added to Kind; the Secret is a `CHANGE_ME` placeholder.

### Monitoring

- Monitoring services retain their separate containers, network, and named
  volumes.
- Prometheus (19090) and Grafana (13000) are loopback-bound and returned
  HTTP 200 health checks. Prometheus Node Exporter target is up.
- The automated dashboard is at
  `http://localhost:13000/d/devops-infrastructure-auto/devops-infrastructure-monitoring-automated`
  and reuses the existing `prometheus` datasource (UID
  `cg6g3n6df2cqob`). Its 11 working panels show CPU and memory usage, available
  and total memory, disk usage and free space, network receive/transmit,
  system uptime, Node Exporter health, and Prometheus target health. It
  refreshes every 30 seconds and has an instance selector. The existing
  manually created `DevOps Infrastructure Monitoring` dashboard remains
  unchanged.
- Node Exporter reports Docker Desktop Linux VM/container metrics, not all
  native Windows metrics. Application-specific Prometheus metrics are not
  implemented.
- Kubernetes pod/container metrics are absent: `kube_pod_info`,
  `container_cpu_usage_seconds_total`, and
  `container_memory_working_set_bytes` returned no series. Collecting these
  requires kube-state-metrics for Kubernetes object state and an authenticated
  Prometheus scrape of kubelet/cAdvisor metrics. Metrics Server only supports
  `kubectl top`; it does not provide Prometheus metrics. Do not deploy these
  until the currently unstable Kind control plane and available memory have
  been reassessed.

### AWS and LocalStack

- AWS CLI offline examples were run using CLI skeletons. No AWS credentials,
  profiles, account calls, or resources were used.
- LocalStack is not running. Its current startup process requires an auth
  token; no account or token was created.

## Pending Actions

1. Review the pull request from `feature/devops-publish-iac-k8s` to `main`;
   do not merge without explicit approval.
2. Before the Jenkins push stage can run, add the Docker Hub Username with
   password credential `dockerhub-credentials` through the authenticated
   Jenkins UI. After merge and credential setup, verify the real Jenkins
   build, JUnit results, archived JaCoCo/security reports, both Trivy scans,
   and image push.
3. Continue observing Kind control-plane restart counts without raising its
   resource cap. Keep Terraform plan-only and do not deploy until the cluster
   and database path are healthy.
4. Resolve the old Compose API mount only with explicit approval; do not
   recreate the existing container or touch its database/secret/volume.
5. LocalStack exercises require the user's decision about its auth token.
