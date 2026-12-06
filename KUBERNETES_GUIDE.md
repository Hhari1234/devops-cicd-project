# Kubernetes, Kind, and Helm

## Current cluster

- Kind cluster: `devops-lab`, Kubernetes v1.34.3.
- Docker node resource cap: 2 CPU / 2 GiB. Keep it unchanged.
- Node was Ready and `/readyz?verbose` passed during the latest check.
- Helm release `devops-api` in `devops-helm`: deployed, 1/1 available.
- The raw `default/devops-api` deployment is scaled to 0 to avoid running a
  second copy.

The control plane is not yet stable: controller-manager and scheduler each
reported 12 restarts, with recent API readiness and liveness failures and
leader-election events. Both were Running at the latest check. A previous
terminated-container log was no longer available. A `docker stats` sample
showed the Kind node using about 773 MiB of its 2 GiB limit and 65% CPU. Do not
increase the configured cap; reduce concurrent local workload and continue
observing before claiming stability.

## Resources and database behavior

`kubernetes/configmap.yaml` contains the ConfigMap, a placeholder Secret, a
Deployment, and a ClusterIP Service. The Helm chart provides the equivalent
release resources. Both use a non-root identity, read-only root filesystem,
resource requests/limits, and HTTP probes on `/`.

No PostgreSQL instance is deployed inside Kind. The `/db` endpoint depends on
PostgreSQL and is not a Kubernetes readiness probe. The Secret and Helm value
contain only the placeholder `CHANGE_ME`; do not commit a real password or
print Secret contents.

## Safe inspection

```powershell
kind get clusters
kubectl --context kind-devops-lab get nodes
kubectl --context kind-devops-lab get pods -A
kubectl --context kind-devops-lab get events -A --sort-by=.lastTimestamp
helm --kube-context kind-devops-lab -n devops-helm status devops-api
helm lint helm\devops-api
helm template devops-api helm\devops-api --namespace devops-helm
```

For a loopback-only service check, use a temporary port-forward and stop only
that port-forward process after testing. The Helm service returned HTTP 200
through this check previously. Do not recreate the Kind cluster or alter the
existing Docker Desktop Kubernetes context.
