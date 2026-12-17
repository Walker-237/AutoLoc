# Monitoring notes

## Architecture
- Spring Boot Actuator exposes `/actuator/health` and `/actuator/prometheus`.
- Micrometer's Prometheus registry formats the metrics.
- Prometheus (port 9090) scrapes the app every 5 seconds through `host.docker.internal:8080`.
- Grafana (port 3000) reads from Prometheus (`http://prometheus:9090` from inside Docker) and draws the dashboard.

## Metrics used
| Panel | Query |
|---|---|
| JVM memory used | `jvm_memory_used_bytes` |
| CPU usage | `process_cpu_usage` |
| HTTP request rate | `sum(rate(http_server_requests_seconds_count[1m]))` |
| HTTP response time p95 | `histogram_quantile(0.95, sum by (le) (rate(http_server_requests_seconds_bucket[5m])))` |
| Live threads | `jvm_threads_live_threads` |

## Security
The two actuator endpoints are permitted in `SecurityConfig` before the `/api/**` rules, otherwise Prometheus gets 401.

## What I observed
- Prometheus Targets shows `autoloc-api` as UP, scraped every 5 seconds.
- With no traffic, the HTTP request rate stays at about 0.2 req/s. This is Prometheus itself: one scrape of `/actuator/prometheus` every 5 seconds is 1 request per 5 seconds.
- After running the Postman collection several times, the request rate rises to about 1 req/s, so real traffic is visible on the dashboard.
- JVM memory, CPU usage and live threads (26) are shown as expected.
- The dashboard is saved as `docs/grafana-dashboard.json` and can be imported into Grafana.

## Issue resolved
When I first opened the dashboard, the HTTP request rate panel showed a flat line at about 0.2 req/s even though I was not sending any requests, and I could not see the effect of my own Postman calls. I first thought the panel was not working. The Prometheus target was UP and the other panels (memory, CPU, threads) had data, so the setup itself was fine. The explanation is that the query counts every request the application receives, and Prometheus calls `/actuator/prometheus` itself every 5 seconds (`scrape_interval: 5s`). One request every 5 seconds is exactly 0.2 requests per second. I fixed my test by running the Postman collection several times in a row and waiting for the next scrape: the rate then went up to about 1 req/s, which showed that real traffic was being measured.

A second small problem was that my first dashboard was empty. The JSON of the dashboard I had created contained no panels, so I imported `docs/grafana-dashboard.json` instead, which has the four panels.
