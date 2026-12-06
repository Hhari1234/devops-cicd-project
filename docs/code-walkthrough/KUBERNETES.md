# Kubernetes

[`configmap.yaml`](../../kubernetes/configmap.yaml) defines a placeholder Secret, ConfigMap, Deployment, and ClusterIP Service. The Deployment uses a non-root identity, read-only root filesystem, resource requests/limits, and HTTP probes on `/`.

The `devops-lab` Kind node was Ready and the API `/readyz` returned `ok`. The default raw deployment is 0/0; the Helm-managed deployment in `devops-helm` is 1/1 with 10 pod restarts at inspection. The Terraform namespace `devops-iac-lab` is absent. The Metrics APIService is missing; do not claim Kubernetes CPU/memory monitoring.
