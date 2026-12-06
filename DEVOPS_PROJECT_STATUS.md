# DevOps Project Status

Audit date: 2026-12-06

## Executive Summary

The local Employee Management API, source CI, Docker, security, Terraform,
Ansible, Kind/Helm, and monitoring labs are substantially implemented and have
safe verification evidence. The Jenkins SSH agent is online with pinned
host-key verification. Build #3 reached the Trivy Filesystem Scan stage but
failed on an indentation error in the inline secret-report sanitizer. The
standalone sanitizer and separated scan-stage fix is in [PR #18](https://github.com/Hhari1234/devops-cicd-project/pull/18)
for review; no new Jenkins build has been triggered.

The Kind application is available through Helm, but the control plane remains
unstable under its unchanged resource cap. Production, databases, persistent
volumes, AWS, and Docker Hub have not been modified.

## Final Verification Matrix

| Component | Status | Evidence |
|---|---|---|
| Java/Maven | PASS | Java 21.0.13.1; Windows Maven 3.10.0; `mvn -B clean verify` succeeded locally and in the isolated agent-equivalent run. |
| JUnit | PASS | 8 tests, 0 failures, 0 errors, 0 skipped. |
| JaCoCo | PASS | HTML/XML report generated; line coverage 23/66 (34.8%), branch coverage 2/12 (16.7%). |
| Git/GitHub | PARTIAL | PR #17 is merged. [PR #18](https://github.com/Hhari1234/devops-cicd-project/pull/18) contains the Jenkins Trivy sanitizer fix and awaits review/merge. No direct main push. |
| GitHub Actions | PASS | PR #18 run [47630909392](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47630909392) passed build, tests, source/secret scans, sanitization, and artifact upload. The main-only Docker job was skipped as intended. |
| Jenkins controller | PASS | Jenkins 2.580.3 UI accessible at `http://localhost:8085`; controller container running. |
| Jenkins agent | PASS | Jenkins node log reports host-key match, successful SSH authentication, remoting channel started, agent online. |
| Jenkins pipeline | FAILED | Build #3 failed in Trivy Filesystem Scan with `IndentationError` in the inline Python sanitizer. PR #18 replaces it with a standalone allowlist sanitizer; a post-merge Jenkins run is still required. |
| Docker | PASS | Docker 29.5.3; image build succeeded; isolated API returned HTTP 200 on `/` and `/db`; Compose config validation passed. |
| Docker Hub | NOT STARTED | No image was pushed. |
| PostgreSQL | PASS | Existing Compose PostgreSQL healthy; prior read-only query returned 2 employee rows. Existing data volume preserved. |
| Neon | PARTIAL | Existing production integration is documented; credentials were not accessed, so no direct Neon connection test was made. |
| Vercel | PASS | Existing production `/` and `/db` endpoints returned HTTP 200 in the latest application audit. No production changes were made. |
| Trivy | PASS | Repository, sanitized secret, and OS-image scans completed with no HIGH/CRITICAL findings at scan time. Java DB download was skipped for image scanning due to its large first-time download. |
| Terraform | PASS | Terraform 1.17.2 `fmt -check` and `validate` passed; plan: 1 add, 0 change, 0 destroy. No apply. |
| Ansible | PASS | Ubuntu WSL Ansible Core 2.20.1 syntax and check-mode passed; last read-only recap: changed=0, failed=0, unreachable=0. |
| AWS/LocalStack | PARTIAL | AWS CLI 2.43.3 offline skeleton exercises only; no AWS API calls/resources. LocalStack not installed because its startup needs an auth token. |
| Kubernetes/Kind | PARTIAL | `devops-lab` node Ready and `/readyz?verbose` passed. Helm app is 1/1. Controller-manager and scheduler each have 12 restarts and recent health/leader-election events; do not call the cluster stable. |
| Helm | PASS | `devops-api` release in `devops-helm` is deployed, 1/1 available; prior loopback port-forward returned HTTP 200. |
| Prometheus | PASS | `http://localhost:19090/-/healthy` returned HTTP 200; Node Exporter target reported `up`. |
| Grafana | PASS | `http://localhost:13000/api/health` returned HTTP 200; Node Exporter dashboard is provisioned. |

## Git and Review Boundaries

- Working base was `fix/vercel-maven-pom-header`; its commit is already an
  ancestor of `origin/main`.
- New implementation and documentation must be placed on a feature branch.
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
  indentation-sensitive inline Python sanitizer. PR #18 replaces it with
  `scripts/sanitize_trivy_secrets.py` and separates the secret scan stage.
- Pipeline/JUnit plugins are installed; HTML Publisher and JaCoCo publisher
  plugins are not. JUnit uses the installed plugin; JaCoCo reports are
  archived as HTML/XML files.
- An isolated agent-equivalent run passed Java/Maven preflight,
  `mvn -B clean verify`, JUnit, JaCoCo, package, and Docker build. The PR #18
  sanitizer passed syntax, synthetic-secret, and isolated Trivy checks. The
  current Jenkinsfile linter endpoint requires authentication; the updated
  pipeline has not run in Jenkins. No image was pushed.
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

- Terraform exercise uses `terraform_data` only; no provider or cloud
  resources. Plan showed 1 add, 0 change, 0 destroy. No apply/destroy.
- Ubuntu 26.04 WSL Ansible playbook is read-only by default and targets only
  localhost. Its host-change examples are guarded by
  `apply_demo_changes: false`.

### Kind and Helm

- Kind cluster `devops-lab`, Kubernetes v1.34.3, stays within the 2 CPU /
  2 GiB resource cap. The existing Docker Desktop Kubernetes context was not
  changed.
- At the latest check, the node was Ready and API `/readyz?verbose` passed.
  Controller-manager and scheduler each reported 12 restarts. Recent events
  include probe failures and leadership reacquisition; previous terminated
  container logs were unavailable.
- Helm `devops-api` remains 1/1 Ready in `devops-helm`. The duplicate raw
  deployment is 0 replicas. No PostgreSQL was added to Kind; the Secret is a
  `CHANGE_ME` placeholder.

### Monitoring

- Monitoring services retain their separate containers, network, and named
  volumes.
- Prometheus (19090) and Grafana (13000) are loopback-bound and returned
  HTTP 200 health checks. Prometheus Node Exporter target is up.
- Node Exporter reports Docker Desktop Linux VM/container metrics, not all
  native Windows metrics. Application-specific Prometheus metrics are not
  implemented.

### AWS and LocalStack

- AWS CLI offline examples were run using CLI skeletons. No AWS credentials,
  profiles, account calls, or resources were used.
- LocalStack is not running. Its current startup process requires an auth
  token; no account or token was created.

## Pending Actions

1. Review [PR #18](https://github.com/Hhari1234/devops-cicd-project/pull/18).
   Do not merge without explicit user approval.
2. After approval and merge, trigger the existing Jenkins `*/main` job and
   inspect a real build. Verify JUnit results, archived JaCoCo/security
   reports, Docker build, both Trivy scans, and the image scan.
3. Continue observing Kind control-plane restart counts without raising its
   resource cap.
4. Resolve the old Compose API mount only with explicit approval; do not
   recreate the existing container or touch its database/secret/volume.
5. LocalStack exercises require the user's decision about its auth token.
