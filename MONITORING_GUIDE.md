# Prometheus and Grafana

The isolated monitoring stack is defined in
[monitoring/compose.yaml](./monitoring/compose.yaml). Its containers,
network, and named volumes are distinct from the application Compose project.
No duplicate monitoring stack was created.

| Service | Local URL / target | Latest evidence |
|---|---|---|
| Prometheus | `http://localhost:19090` | `/-/healthy` returned HTTP 200 |
| Grafana | `http://localhost:13000` | `/api/health` returned HTTP 200 |
| Node Exporter | `node-exporter:9100` on the private monitoring network | Prometheus target health `up` |

Grafana provisions a Prometheus datasource and Node Exporter dashboard.
Anonymous Grafana access is read-only. Web ports bind to loopback. Node
Exporter reports Docker Desktop's Linux VM/container host metrics, not all
native Windows host metrics. The application does not currently expose
application-specific Prometheus metrics, and the Kind Metrics API is
unavailable. Do not add a metrics-server or duplicate monitoring stack while
the Kind control plane is unstable and host memory is low.

Validate without changing running services:

```powershell
docker compose -f monitoring\compose.yaml config --quiet
curl.exe -i http://127.0.0.1:19090/-/healthy
curl.exe -i http://127.0.0.1:13000/api/health
```

The stack's data volumes are named `local-monitoring-prometheus-data` and
`local-monitoring-grafana-data`. Do not remove them as part of routine
troubleshooting.
