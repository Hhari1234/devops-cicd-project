# End-to-End Code Flow

This walkthrough follows a real, already-merged runtime configuration change. It does not add or invent an application feature.

## Example change from Git history

Commit [`7890f2b`](https://github.com/Hhari1234/devops-cicd-project/commit/7890f2b84a1ed70477a0a052a079ababaae3304d), merged by [PR #15](https://github.com/Hhari1234/devops-cicd-project/pull/15), changed [`App.java`](../src/main/java/com/devops/App.java) to:

- Resolve the runtime port from `PORT`, then `SERVER_PORT`, then `8080`.
- Pass PostgreSQL connection options as JDBC properties and use `DB_SSLMODE` when set.
- Add unit tests for the port precedence and defaults in [`AppTest.java`](../src/test/java/com/devops/AppTest.java).

The application still has the same two routes; this change prepares runtime configuration rather than adding CRUD behavior.

<!-- mermaid-checked: no \n, no em-dash/en-dash, no {} in labels, subgraphs are id["label"], arrows are -->|"label"|, all subgraphs closed by end, ids unique -->
```mermaid
flowchart TD
    Change["Existing App.java runtime configuration change"]
    Commit["Commit 7890f2b"]
    PullRequest["PR 15 review"]
    PRChecks["PR build and test security checks"]
    Merge["Merge commit 27c90e2"]
    MainWorkflow["Main workflow 47642492346"]
    MavenTests["Maven and JUnit"]
    TrivySource["Trivy source and secret scans"]
    DockerBuild["Docker image build"]
    TrivyImage["Trivy image scan"]
    DockerHub["Docker Hub latest and SHA tags"]
    Jenkins["Separate Jenkins SCM pipeline"]
    KindLab["Separate local Kind and Helm lab"]
    IaC["Terraform plan only"]
    Ansible["Ansible read-only preflight"]
    NodeExporter["Node Exporter"]
    Prometheus["Prometheus"]
    Grafana["Grafana"]

    Change -->|"tracked in"| Commit
    Commit -->|"submitted for review"| PullRequest
    PullRequest -->|"triggered"| PRChecks
    PRChecks -->|"approved and merged"| Merge
    Merge -->|"main source"| MainWorkflow
    MainWorkflow -->|"compiles and tests"| MavenTests
    MavenTests -->|"continues after success"| TrivySource
    TrivySource -->|"main-only image job"| DockerBuild
    DockerBuild -->|"scan before publish"| TrivyImage
    TrivyImage -->|"successful run"| DockerHub
    Merge -.->|"independent SCM job"| Jenkins
    Change -.->|"local image is loaded separately"| KindLab
    KindLab -.->|"not wired to CI apply"| IaC
    KindLab -.->|"not wired to deployment"| Ansible
    NodeExporter -->|"scraped by"| Prometheus
    Prometheus -->|"queried by"| Grafana
```

> The monitoring path currently scrapes Node Exporter only. Terraform and Ansible are independent exercises, not automated deployment stages.

## Stage evidence

1. **Development:** The example commit changed existing port/database configuration. No application source changes are part of this documentation branch.
2. **Git and GitHub:** PR #15 merged the change on 2026-12-05. The PR workflow passed its build and test/security jobs; the main-only Docker job was skipped on the PR.
3. **GitHub Actions:** The original PR run [47530993732](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47530993732) covered build and tests/security; the Docker job is main-only. The latest full main run [47642492346](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47642492346), on `384c01e`, passed build, tests/security, image scan, and Docker Hub push. It verifies the current pipeline, not a second run of the original PR commit.
4. **Maven and tests:** A fresh `mvn -B verify` completed successfully: 8 tests, 0 failures, 0 errors, 0 skipped. JaCoCo reports 23/66 lines and 2/12 branches covered.
5. **Docker:** The Dockerfile builds with Maven and packages a Java 21 runtime image as non-root UID 10001.
6. **Security and publication:** GitHub Actions ran source vulnerability/misconfiguration and separate secret scans, sanitized the secret report before artifact upload, scanned the built image, then pushed. The current public `latest` manifest is `linux/amd64` with digest `sha256:0f80a2b37921226405b4a57d6fba9e02e2ad08b84f97d2eca9e9e6e3547a6007`.
7. **Jenkins:** The repository pipeline is separate from GitHub Actions. Docker Hub contains a `jenkins-5` tag, but Jenkins' anonymous API returned 403; a Jenkins stage-view screenshot and authenticated build result are pending.
8. **Kubernetes and Helm:** The existing local Helm release is 1/1. It uses `devops-cicd-project:local`; it is not automatically updated from the Docker Hub tags.
9. **Terraform and Ansible:** Terraform formatting and validation passed, with no plan/apply in this task. Ansible's safe check-mode passed with no changes; its optional Kind inspection remained disabled.
10. **Monitoring:** Prometheus has one active Node Exporter target. Grafana has an automatically provisioned dashboard; Kubernetes and application metrics are not collected. The latest Kind read-only inspection found the scheduler in `CrashLoopBackOff` and `kubectl top nodes` reports that the Metrics API is unavailable; no cluster changes were made.

The PR workflow for the original code change is available at [run 47530993732](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47530993732). The latest successful post-merge pipeline evidence is [run 47642492346](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47642492346).
