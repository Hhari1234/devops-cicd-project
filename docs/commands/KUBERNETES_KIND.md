# Kubernetes and Kind

The local cluster context is `kind-devops-lab`. Current cluster health is degraded: the scheduler was observed in `CrashLoopBackOff`, and the Metrics API is unavailable. Use read-only inspection only.

```powershell
kubectl config current-context
kubectl --context kind-devops-lab get nodes -o wide
kubectl --context kind-devops-lab get pods -A -o wide
kubectl --context kind-devops-lab get deployments,services -A
```

This command currently fails because Metrics Server is not available:

```powershell
kubectl --context kind-devops-lab top nodes
```

Do not install an exporter, modify the cluster, delete pods, or change Kind resource limits just to obtain evidence. Do not retrieve Kubernetes Secret values. Kubernetes workload metrics are not currently scraped by Prometheus.
