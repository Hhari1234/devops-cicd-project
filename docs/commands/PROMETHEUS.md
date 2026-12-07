# Prometheus

**What it does:** Prometheus collects and stores time-series metrics. **Why here:** it scrapes the local Node Exporter for monitoring (separate local lab). **Shell:** Windows PowerShell.

Prometheus is loopback-bound at `http://localhost:19090`; the active scrape job is `node-exporter`, target `node-exporter:9100`.

## Health and targets

```powershell
(Invoke-WebRequest -Uri http://localhost:19090/-/healthy).StatusCode
(Invoke-RestMethod -Uri http://localhost:19090/api/v1/targets).data.activeTargets |
  Select-Object job, health, lastError
```

## Query current metrics

```powershell
$query = [uri]::EscapeDataString('up')
Invoke-RestMethod -Uri "http://localhost:19090/api/v1/query?query=$query"
```

Observed live PromQL examples include `up`, `node_memory_MemAvailable_bytes`, `node_memory_MemTotal_bytes`, and five-minute receive/transmit network rates. The current `up` series identifies Node Exporter as healthy. The configuration has no Kubernetes or application scrape jobs.

Avoid broad output dumps when preparing screenshots; select only the metric and health fields needed.
## Alert rules

Alert rules live in \monitoring/prometheus/alerts.yml\ and cover application availability, error rate, latency, JVM heap, and node exporter health. Prometheus loads them via \ule_files\ in \monitoring/prometheus/prometheus.yml\.
