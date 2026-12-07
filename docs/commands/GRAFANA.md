# Grafana

**What it does:** Grafana visualizes metrics from Prometheus as dashboards. **Why here:** it is the monitoring UI for the local Node Exporter metrics (separate local lab). **Shell:** Windows PowerShell.

Grafana is loopback-bound at `http://localhost:13000`. The provisioned dashboard reuses the existing Prometheus datasource (`prometheus`, UID `cg6g3n6df2cqob`) and does not create a duplicate.

## Health and datasource identity

```powershell
Invoke-RestMethod -Uri http://localhost:13000/api/health |
  Select-Object database, version
Invoke-RestMethod -Uri http://localhost:13000/api/datasources/name/prometheus |
  Select-Object name, uid, type, url
```

## Dashboard

Open the provisioned dashboard at:

`http://localhost:13000/d/devops-infrastructure-auto/devops-infrastructure-monitoring-automated`

It has 11 panels, a 30-second refresh, and an instance selector. The existing manually created `DevOps Infrastructure Monitoring` dashboard is preserved. The metrics describe the monitored Docker Desktop Linux environment, not native Windows host usage or Kubernetes workload usage.

Do not change authentication, datasource configuration, provisioning, or persistent Grafana data while collecting evidence.
## Dashboards

- \monitoring/grafana/dashboards/devops-java-api.json\: application dashboard using http_requests_total, http_errors_total, http_request_duration_seconds, jvm_memory_used_bytes, jvm_threads_live_threads, process_uptime_seconds.
- \monitoring/grafana/dashboards/kubernetes-workloads.json\: Kubernetes workload dashboard. Panels require kube-state-metrics and metrics-server; they show No data until those are installed.
