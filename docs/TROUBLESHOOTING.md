# Troubleshooting and Known Limitations

This page records current observations; it is not a reason to recreate or reset existing services.

## Local Compose API

`compose-postgres` was healthy. `compose-java-api` was observed in `Exited (127)` state. It was not restarted, deleted, or recreated. Follow the careful mount diagnosis in [DEVOPS_TROUBLESHOOTING.md](../DEVOPS_TROUBLESHOOTING.md) before proposing a repair.

## Jenkins

The anonymous Jenkins API request returned HTTP 403. The public Docker Hub repository contains a `jenkins-5` tag, but that is not a substitute for inspecting the authenticated Jenkins build and stage view. Do not print credential values. Capture the build from the authenticated UI when available.

## Kind and Helm

The Kind node is Ready and `/readyz` returned `ok`; the Helm release is 1/1. At the latest read-only inspection, the API server, controller-manager, scheduler, and Helm pod had 6, 27, 25, and 10 restarts respectively. Do not raise the cluster resource cap or redeploy while investigating.

The `v1beta1.metrics.k8s.io` APIService is absent and `kubectl top nodes` reports that the Metrics API is unavailable. Metrics Server would support `kubectl top`; Prometheus Kubernetes metrics need a separate, authenticated kubelet/cAdvisor scrape and kube-state-metrics. Do not install exporters on the unstable cluster without a fresh resource review.

## Terraform and Ansible

Terraform formatting and validation pass. The Terraform-managed namespace is absent because no apply was run. Ansible's default playbook runs local read-only checks; its optional Kind checks remained disabled.

## Monitoring

Prometheus currently has only the `node-exporter` scrape target. Grafana's host dashboard therefore cannot show Kubernetes pod/container or Java application metrics. Node Exporter reflects the Docker Desktop Linux VM and its mounted filesystems.

See the existing [troubleshooting guide](../DEVOPS_TROUBLESHOOTING.md) for Jenkins SSH, Node Exporter, Trivy, and LocalStack details.
