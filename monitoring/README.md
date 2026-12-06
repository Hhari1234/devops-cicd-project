# Local monitoring lab

This standalone Compose project runs Prometheus, Grafana, and Node Exporter without joining the application's Compose network or using its volumes and secrets.

Start it from the repository root with `docker compose -f monitoring/compose.yaml up -d`. Prometheus is available at <http://localhost:19090> and Grafana at <http://localhost:13000>. Grafana allows anonymous read-only dashboard access and provisions the Prometheus datasource and **Node Exporter** dashboard automatically. Both web interfaces bind to loopback only.

The Node Exporter container reads host `/proc`, `/sys`, and `/` paths. Docker Desktop on Windows or macOS reports its Linux VM/container host metrics rather than all native host metrics.
