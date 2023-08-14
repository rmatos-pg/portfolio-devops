# Grafana Dashboards - Architecture

## Flow

```
Prometheus (scrape targets)
    |
    v
http_requests_total, http_request_duration_seconds
    |
    +---> Grafana dashboards (rate, histogram_quantile)
    |
    +---> Alert rules (for: 5m, retry evaluation)
```

## Alerts

- HighErrorRate: 5xx rate > 0.1 for 5m.
- HighLatency: p95 > 2s for 5m.
