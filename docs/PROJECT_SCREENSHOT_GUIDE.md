# Project Screenshot Guide

## Status

The requested portfolio set is 123 screenshots across 16 technology folders. At this update, **6 PNG screenshots are saved and visually verified**; 117 remain pending. Browser captures were saved by [`capture_browser_evidence.py`](../scripts/capture_browser_evidence.py), which uses installed Microsoft Edge through Playwright, opens allow-listed pages without an authenticated profile, and checks for expected visible content before accepting a PNG. The detailed register is in [`PROJECT_EVIDENCE.md`](PROJECT_EVIDENCE.md), and the source/runtime checklist is in [`screenshots/README.md`](screenshots/README.md).

The saved images cover Prometheus targets, three Grafana views, the public GitHub Actions run, and the public Docker Hub image page. The required actual-terminal test image could not be saved: the available Computer Use UI can display genuine app screens but does not export them to a repository path. No synthetic terminal rendering or shell-based desktop-capture workaround was used. Terminal/desktop captures and all other slots remain pending.

## Folder inventory

| Folder | Capture area | Current status |
|---|---|---|
| `docs/screenshots/01-project-structure/` | Repository layout | 0 PNGs; pending |
| `docs/screenshots/02-source-code/` | Java application, tests, and build configuration | 0 PNGs; pending; non-existent layers are N/A |
| `docs/screenshots/03-git-github/` | Commit and pull request history | 0 PNGs; pending |
| `docs/screenshots/04-github-actions/` | Workflow and job results | 1 verified PNG |
| `docs/screenshots/05-maven-testing/` | Maven, JUnit, and JaCoCo results | 0 PNGs; pending |
| `docs/screenshots/06-docker/` | Docker build and local Compose/DB state | 0 PNGs; pending |
| `docs/screenshots/07-jenkins/` | Jenkins pipeline and stages | 0 PNGs; pending; authenticated result not verified |
| `docs/screenshots/08-dockerhub/` | Published image and manifest | 1 verified PNG |
| `docs/screenshots/09-trivy-security/` | Source, secret, and image scan evidence | 0 PNGs; pending |
| `docs/screenshots/10-terraform/` | Formatting, validation, and plan-only output | 0 PNGs; pending; no current plan |
| `docs/screenshots/11-ansible/` | Local ping, syntax, and check-mode output | 0 PNGs; pending |
| `docs/screenshots/12-kubernetes/` | Kind nodes, pods, deployments, and services | 0 PNGs; pending; cluster currently degraded |
| `docs/screenshots/13-helm/` | Helm release | 0 PNGs; pending |
| `docs/screenshots/14-prometheus/` | Targets and live PromQL queries | 1 verified PNG |
| `docs/screenshots/15-grafana/` | Existing datasource and provisioned dashboard | 3 verified PNGs |
| `docs/screenshots/16-end-to-end-pipeline/` | Architecture and code-flow views | 0 PNGs; pending |

## Browser capture procedure

Run `python scripts\capture_browser_evidence.py --capture <name>` with one of the allow-listed choices shown by `--help`. Captures are sequential; each page must return a successful HTTP status, contain its expected visible labels, and produce a valid PNG of a minimum size. The helper does not use a browser profile, credentials, or terminal output. Check each resulting PNG visually and link it only after verification.

Never capture `.env`, `.env.neon`, `secrets/`, credentials, private keys, raw Trivy secret reports, or database rows. For Kubernetes, show the current state honestly; do not hide the scheduler failure or claim Metrics API availability. Mark non-existent application layers N/A rather than creating placeholder source code. Keep `DevOps_VSCode_Audit.txt` and `oracleJdk-27/` untracked and untouched.

## Capture limitations

- The authenticated Jenkins build and stage view are not verified; do not capture a guessed successful build.
- A genuine terminal/desktop screenshot remains pending because the available UI capture channel cannot save its image output into the repository.
- A Terraform plan is not available from this verification. Do not run `apply` to create evidence.
- The Kind scheduler was observed in `CrashLoopBackOff`, and `kubectl top nodes` returned `Metrics API not available`. Do not modify the cluster to improve a screenshot.
- Existing manual Grafana dashboard and persistent monitoring data must remain unchanged.
- No command-line screen-capture method was used; screenshot files must come from the actual desktop UI.
