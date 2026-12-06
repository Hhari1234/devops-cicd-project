# End-to-End Pipeline Evidence

This evidence follows a real, merged application change and distinguishes verified CI from independent local services. It does not claim that every job was run for the same commit or that Jenkins was verified.

## Real code change

Commit [`7890f2b`](https://github.com/Hhari1234/devops-cicd-project/commit/7890f2b84a1ed70477a0a052a079ababaae3304d), merged by [PR #15](https://github.com/Hhari1234/devops-cicd-project/pull/15), updated [`App.java`](../src/main/java/com/devops/App.java) to use `PORT`, then `SERVER_PORT`, then `8080`, and pass PostgreSQL SSL mode through JDBC properties. [`AppTest.java`](../src/test/java/com/devops/AppTest.java) gained three tests for the port precedence and defaults. No model/controller/service/repository layers were introduced; database access remains direct JDBC in `App`.

## Verified workflow and outcomes

| Stage | Evidence | Result |
|---|---|---|
| Pull request | [PR #15](https://github.com/Hhari1234/devops-cicd-project/pull/15) and [PR workflow run 47530993732](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47530993732) | PR checks covered build and tests/security. Docker publication is main-only. |
| Local Maven | `mvn -B verify` | `BUILD SUCCESS`; 8 tests, 0 failures, 0 errors, 0 skipped. JaCoCo: 23/66 lines and 2/12 branches. |
| Latest main CI | [Run 47642492346](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47642492346), head `384c01ec3f81cf49ed21b71e74dfc05a411b14b0` | Build, test/source-security, and image build/scan/push jobs all succeeded. This validates the current main pipeline, not a second run of PR #15. |
| Source security | Run 47642492346 | Filesystem vulnerability/misconfiguration and separate secret scan completed; report sanitization/removal step passed before artifact upload. Do not expose raw reports. |
| Image security and publish | Run 47642492346 | Image scan succeeded before Docker Hub login/push. Current public `latest` manifest is `linux/amd64`, digest `sha256:0f80a2b37921226405b4a57d6fba9e02e2ad08b84f97d2eca9e9e6e3547a6007`. |
| Jenkins | [`Jenkinsfile`](../Jenkinsfile), `jenkins-lab` and `jenkins-docker-agent` containers are running | The anonymous Jenkins API returned HTTP 403. A `jenkins-5` image tag exists, but authenticated build and stage results remain unverified. |
| Terraform and Ansible | Local read-only validation | Terraform formatting and validation passed. Ansible ping, syntax, and check-mode passed with `changed=0`; no Terraform plan/apply or Ansible changes were made. |
| Kind and Helm | Read-only Kubernetes and Helm queries | Helm release `devops-api` is deployed with its API pod 1/1. Latest pod listing showed the scheduler in `CrashLoopBackOff`; `kubectl top nodes` reports Metrics API unavailable. No cluster changes were made. |
| Monitoring | Prometheus/Grafana APIs and dashboard UI | The `node-exporter:9100` target is up; all 11 dashboard PromQL queries returned live series from Prometheus. The dashboard opened with CPU, memory, uptime, exporter health, and disk values visible; network/target panels were still loading in the browser observation. No Kubernetes or application Prometheus metrics are collected. |

## Pipeline boundaries

- GitHub Actions on `main` builds, tests, scans source and image, then pushes the scanned image. The Docker job is gated on successful tests and the `main` branch.
- Jenkins is a separate SCM pipeline in [`Jenkinsfile`](../Jenkinsfile). A published tag is not proof of a Jenkins run.
- Local Docker Compose, Terraform, Ansible, Kind/Helm, Prometheus, and Grafana are separate labs. They are not automatically deployed by the GitHub workflow.
- The Compose PostgreSQL container remains healthy; a read-only count query returned 2. The Compose API container is currently stopped. No data or containers were changed.
- Prometheus scrapes only `node-exporter:9100`. The Grafana dashboard reports host/container metrics from that exporter; it does not represent Kubernetes workload metrics.

## Evidence links

- [Full historical code-flow walkthrough](END_TO_END_CODE_FLOW.md)
- [Current verified-results register](PROJECT_EVIDENCE.md)
- [Screenshot inventory and save procedure](PROJECT_SCREENSHOT_GUIDE.md)
- [Commands by technology](commands/COMMAND_REFERENCE.md)

## Screenshots

The following are genuine browser captures of the actual GitHub Markdown source. GitHub's rendered preview showed Mermaid loading placeholders, so these are explicitly source views, not claims that the diagrams rendered successfully.

**`end-to-end-architecture.png` - Completed.** Architecture document source; rendered Mermaid view remains Pending.

![Architecture document source](screenshots/16-end-to-end-pipeline/end-to-end-architecture.png)

**`end-to-end-pipeline.png` - Completed.** Code-flow document source and stage boundaries; rendered Mermaid view remains Pending.

![End-to-end code-flow source](screenshots/16-end-to-end-pipeline/end-to-end-pipeline.png)

The screenshot set currently contains 36 validated PNGs of the 123 requested; the remaining items are genuinely blocked (authenticated Jenkins, uninstalled Ansible, and OS-level VS Code window capture) rather than merely pending. The full embedded register is in [`PROJECT_EVIDENCE.md`](PROJECT_EVIDENCE.md).
