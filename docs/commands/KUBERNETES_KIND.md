# Kubernetes and Kind

**What it does:** Kubernetes orchestrates containerized workloads; Kind runs a local Kubernetes cluster inside Docker containers.

**Why in this project:** It hosts the Helm-deployed Java API and the Terraform lab namespace locally. It is a separate local lab, not a step in GitHub Actions or Jenkins.

**Shell:** Windows PowerShell.

**Install / version check:**

```powershell
kubectl version --client
kind get clusters
```

Expected: a client version line and a cluster named `devops-lab`.

## Read-only inspection (safe)

The local cluster context is `kind-devops-lab`. Current health is degraded: the scheduler and controller-manager were observed in `CrashLoopBackOff`, and the Metrics API is unavailable.

```powershell
kubectl config current-context
kubectl --context kind-devops-lab get nodes -o wide
kubectl --context kind-devops-lab get pods -A -o wide
kubectl --context kind-devops-lab get deployments,services -A
```

Expected: a `Ready` node and pod/deployment/service listings (see [`kubernetes-nodes.png`](../screenshots/12-kubernetes/kubernetes-nodes.png), [`kubernetes-pods.png`](../screenshots/12-kubernetes/kubernetes-pods.png), [`kubernetes-deployments-services.png`](../screenshots/12-kubernetes/kubernetes-deployments-services.png)).

This command currently fails because Metrics Server is not available:

```powershell
kubectl --context kind-devops-lab top nodes
```

## Troubleshooting

- `connection refused` — the Kind control-plane container is not running; start it with `kind` (do not delete the cluster).
- `CrashLoopBackOff` on control-plane pods — known degraded state; do not modify the cluster for evidence.
- `Metrics API not available` — Metrics Server is not installed; this is expected here.

## Workflow connection and safety

Kubernetes is an independent local lab. Do not install an exporter, modify the cluster, delete pods, or change Kind resource limits just to obtain evidence. Do not retrieve Kubernetes Secret values. Kubernetes workload metrics are not currently scraped by Prometheus.