# Project Screenshot Guide

## Status

The requested portfolio set is 123 screenshots across 16 technology folders. **36 genuine PNG screenshots have been saved and validated; the remaining items are genuinely blocked (see Capture limitations).** Captures use two genuine methods: the Edge/Playwright helper [`capture_browser_evidence.py`](../scripts/capture_browser_evidence.py) for allow-listed public/local pages, and Kilo Browser Automation for live pages plus unmodified command output rendered by [`render_evidence_html.py`](../scripts/render_evidence_html.py). Command-output images wrap the exact bytes of real read-only commands (`terraform`, `kubectl`, `helm`, `trivy`, Grafana API) and are labeled as command output, not desktop screenshots. The complete embedded gallery is in [`PROJECT_EVIDENCE.md`](PROJECT_EVIDENCE.md); the source/runtime checklist is in [`screenshots/README.md`](screenshots/README.md).

The images include browser-based configuration/source views, real local Maven reports, live Prometheus/Grafana data, and genuine command output. Three capture classes remain genuinely blocked and were not fabricated: authenticated Jenkins pages (anonymous API returns HTTP 403; no credentials used), Ansible execution (ansible is not installed on this host), and an OS-level VS Code window screenshot (no desktop/window capture tool is available).

## Folder inventory

| Folder | Capture area | Current status |
|---|---|---|
| `docs/screenshots/01-project-structure/` | Repository layout | Completed - 1 PNG |
| `docs/screenshots/02-source-code/` | Java source, tests, and build configuration | Completed - 3 PNGs; VS Code UI capture: Blocked |
| `docs/screenshots/03-git-github/` | Commit history | Completed - 1 PNG |
| `docs/screenshots/04-github-actions/` | Workflow configuration and run | Completed - 2 PNGs |
| `docs/screenshots/05-maven-testing/` | JUnit and JaCoCo reports | Completed - 2 PNGs |
| `docs/screenshots/06-docker/` | Dockerfile and Compose configuration | Completed - 2 PNGs |
| `docs/screenshots/07-jenkins/` | Jenkins pipeline configuration | Completed - 1 PNG; authenticated views: Blocked (auth 403) |
| `docs/screenshots/08-dockerhub/` | Published image and tags | Completed - 2 PNGs |
| `docs/screenshots/09-trivy-security/` | Trivy secret-report sanitizer source and config scan | Completed - 2 PNGs; no secret values |
| `docs/screenshots/10-terraform/` | Terraform configuration, validation, and plan-only output | Completed - 3 PNGs |
| `docs/screenshots/11-ansible/` | Ansible playbook configuration | Completed - 1 PNG; execution: Blocked (ansible not installed) |
| `docs/screenshots/12-kubernetes/` | Kubernetes manifest and live read-only queries | Completed - 4 PNGs; cluster health shown honestly |
| `docs/screenshots/13-helm/` | Helm chart metadata and release status | Completed - 2 PNGs |
| `docs/screenshots/14-prometheus/` | Scrape configuration, targets, and live query | Completed - 3 PNGs |
| `docs/screenshots/15-grafana/` | Dashboard configuration, live panels, and datasource health | Completed - 5 PNGs |
| `docs/screenshots/16-end-to-end-pipeline/` | Architecture and code-flow source documents | Completed - 2 PNGs; rendered Mermaid views pending |

## Browser capture procedure

Run `python scripts\capture_browser_evidence.py --capture <name>` with one of the allow-listed choices shown by `--help`. Captures are sequential; each page must return a successful HTTP status, contain its expected visible labels, and produce a valid PNG of a minimum size. The helper does not use a browser profile, credentials, or terminal output. Check each resulting PNG visually and link it only after verification.

Never capture `.env`, `.env.neon`, `secrets/`, credentials, private keys, raw Trivy secret reports, or database rows. For Kubernetes, show the current state honestly; do not hide the scheduler failure or claim Metrics API availability. Record non-existent application layers as Blocked rather than creating placeholder source code. Keep `DevOps_VSCode_Audit.txt` and `oracleJdk-27/` untracked and untouched.

## Capture limitations

- The authenticated Jenkins build, stage view, and Docker Hub Push evidence are **Blocked**: the anonymous API returns HTTP 403 and the UI redirects to `/login`. No credentials were used and no build result was guessed.
- Ansible execution evidence is **Blocked**: `ansible` is not installed on this host (command not found). The playbook source is still captured.
- An OS-level VS Code window screenshot is **Blocked**: no desktop/window capture tool is available in this environment. Source views are captured from GitHub instead.
- Command-output PNGs (Terraform, Kubernetes, Helm, Trivy, Grafana API) are genuine, unmodified read-only output rendered as labeled evidence cards; they are not desktop terminal screenshots and are labeled as such.
- A Terraform plan is plan-only; `apply` was never run to create evidence.
- The Kind scheduler and controller-manager were observed in `CrashLoopBackOff`, and `kubectl top nodes` returned `Metrics API not available`. Do not modify the cluster to improve a screenshot.
- Existing manual Grafana dashboard and persistent monitoring data must remain unchanged.
- The 123 figure is not reachable as distinct genuine images: only ~41 distinct evidence artifacts are defined, five are genuinely blocked, and padding with fabricated or duplicate images is prohibited.
