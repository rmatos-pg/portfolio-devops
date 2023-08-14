# Grafana Dashboards

Prometheus dashboards and alert rules. HTTP metrics, latency percentiles, error rate alerts.

## Features

- **Dashboards**: Request rate, duration p95.
- **Alerts**: HighErrorRate (5xx), HighLatency (p95 > 2s).
- **Retry**: Alert evaluation uses `for` (5m) to avoid flapping.

## Architecture

See [ARCHITECTURE.md](ARCHITECTURE.md).

## Usage

Import dashboards/http-metrics.json into Grafana. Apply prometheus-rules.yaml to Prometheus/Alertmanager.

## License

MIT
