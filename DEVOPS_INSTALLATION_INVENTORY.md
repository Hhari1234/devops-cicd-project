# DevOps Installation Inventory

Verified from Windows PowerShell, Ubuntu WSL, and the Jenkins agent on
2026-12-06. No tools were installed or upgraded during this work.

| Tool | Windows | Ubuntu WSL | Jenkins agent |
|---|---|---|---|
| Java | 21.0.13.1 | 21.0.13.1 | 21.0.13.1 |
| Maven | 3.10.0 | 3.9.12 | 3.9.9 |
| Git | 2.54.0.windows.1 | Not checked | 2.47.3 |
| Docker CLI | 29.5.3 | 29.5.3 | 26.1.5 |
| Docker Engine | 29.5.3 | 29.5.3 | 29.5.3 |
| Docker Compose | 5.1.4 | Not separately checked | Not installed |
| Trivy | 0.77.0 | 0.77.0 | 0.77.0 |
| Terraform | 1.17.2 | Not in PATH | Not installed |
| AWS CLI | 2.43.3 | Not checked | Not installed |
| kubectl | v1.34.1 | v1.34.1 | Not installed |
| Kind | 0.33.0 | Not in PATH | Not installed |
| Helm | v4.3.2 | Not in PATH | Not installed |
| Ansible Core | Not in PATH | 2.20.1 (Ubuntu 26.04 WSL) | Not installed |

## Services

| Service | Verified status |
|---|---|
| Jenkins controller | `jenkins-lab`, Jenkins 2.580.3, port 8085, 1 GiB / 1 CPU |
| Jenkins SSH agent | `jenkins-docker-agent`, port 2222, 512 MiB / 1 CPU; node online and host-key verified |
| Existing PostgreSQL | `compose-postgres`, port 5434, existing named data volume, 2 employee rows |
| Existing Java API Compose container | `compose-java-api`, stopped; Docker Desktop reports a stale WSL bind-mount startup error |
| Kind cluster | `devops-lab`, Kubernetes v1.34.3; its node is capped at 2 GiB / 2 CPU |
| Prometheus | `prom/prometheus:v2.55.1`, port 19090 |
| Grafana | `grafana/grafana:11.4.0`, port 13000 |
| Node Exporter | `prom/node-exporter:v1.8.2`, private monitoring network |

LocalStack, a Prometheus host binary, Grafana host binary, and a Windows-native Node Exporter were not installed. LocalStack was not started because its current official startup documentation requires an auth token.

## Notes

- Java 24 is additionally installed per the project handover. It was not removed or selected for builds.
- `ansible` is not available in the default `docker-desktop` WSL distribution; it is available in the `Ubuntu` distribution.
- VS Code extension inventory was not repeated; no extensions were installed.
