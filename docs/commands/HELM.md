# Helm

**What it does:** Helm is the package manager for Kubernetes; it deploys applications from charts (templated Kubernetes manifests).

**Why in this project:** It deploys the Java API to the local Kind cluster as release `devops-api` in namespace `devops-helm`. It is a separate local lab, not a step in GitHub Actions or Jenkins.

**Shell:** Windows PowerShell.

**Install / version check:**

```powershell
helm version
```

Expected: a `version.BuildInfo` line (this verification used Helm v4.3.2).

## Read-only release inspection (safe)

Chart path: [`helm/devops-api`](../../helm/devops-api/).

```powershell
helm lint helm\devops-api
helm list -A
helm status devops-api -n devops-helm
helm history devops-api -n devops-helm
helm template devops-api helm\devops-api --namespace devops-helm | Out-Null
```

Expected success indicators: `helm lint` prints `1 chart(s) linted, 0 error(s)`; `helm list -A` shows `devops-api` with STATUS `deployed` (see [`helm-release.png`](../screenshots/13-helm/helm-release.png)). The live release has one API pod ready; the current pod has restarted repeatedly.

## Troubleshooting

- `helm: command not found` — Helm is not installed or not on PATH.
- `release: not found` — wrong namespace; confirm with `helm list -A`.
- `template` errors — run `helm lint` first to surface the failing template.

## Workflow connection and safety

Helm is an independent local lab. The chart's database password is a `CHANGE_ME` placeholder; never replace it with a real credential in source control or include Secret data in a screenshot. No `helm upgrade`, `helm uninstall`, or deployment change was run during verification. The Kind cluster has control-plane instability; do not modify it to improve evidence.## Rollback procedure

1. Identify previous release: \helm history devops-api -n devops\.
2. Roll back: \helm rollback devops-api <revision> -n devops\.
3. Or pin image: \helm upgrade devops-api ./helm/devops-api -n devops --set image.tag=<previous-sha>\.
4. Verify: \kubectl rollout status deployment/devops-api -n devops\ and \curl http://<host>/health\.
