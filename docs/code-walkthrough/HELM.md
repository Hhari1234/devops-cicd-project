# Helm

The chart under [`helm/devops-api`](../../helm/devops-api/Chart.yaml) renders ConfigMap, placeholder Secret, Deployment, and Service resources. The current values use the local image `devops-cicd-project:local`, one replica, and bounded CPU/memory.

`helm lint` passed and `helm template` rendered successfully. The existing `devops-api` release in `devops-helm` is `deployed` with its Deployment 1/1. This local release is not wired to the Docker Hub publish job.
