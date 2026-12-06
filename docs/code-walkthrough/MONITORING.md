# Monitoring

[`monitoring/compose.yaml`](../../monitoring/compose.yaml) defines Prometheus, Node Exporter, and Grafana on a separate network with dedicated named volumes. [`prometheus.yml`](../../monitoring/prometheus/prometheus.yml) scrapes only `node-exporter:9100` every 15 seconds.

The target is `up`; Grafana's existing automated dashboard contains 11 working CPU, memory, disk, network, uptime, and health panels. Its host values describe the Docker Desktop Linux VM, not native Windows. No Kubernetes or application-specific metrics are collected. See the [monitoring guide](../../MONITORING_GUIDE.md).
