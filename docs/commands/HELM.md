# Helm

Chart path: [`helm/devops-api`](../../helm/devops-api/). Existing release: `devops-api` in namespace `devops-helm`.

## Read-only release inspection

```powershell
helm lint helm\devops-api
helm status devops-api -n devops-helm
helm history devops-api -n devops-helm
helm template devops-api helm\devops-api --namespace devops-helm | Out-Null
```

The live release is deployed with one API pod ready. The current pod has restarted repeatedly. The chart's database password is a `CHANGE_ME` placeholder; never replace it with a real credential in source control or include Secret data in a screenshot.

No `helm upgrade`, `helm uninstall`, or deployment change was run during verification. The Kind cluster currently has control-plane instability; do not modify it to improve dashboard evidence.
