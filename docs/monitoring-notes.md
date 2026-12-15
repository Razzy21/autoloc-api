# AutoLoc – Monitoring Notes

## Architecture
- **Spring Boot Actuator** exposes `/actuator/health` and `/actuator/prometheus`.
- **Micrometer Prometheus Registry** formats metrics for Prometheus.
- **Prometheus** (Docker, port 9090) scrapes the app every 5s at `host.docker.internal:8081`.
- **Grafana** (Docker, port 3000) queries Prometheus via `http://prometheus:9090` (Docker service name).

## Selected metrics
| Panel | PromQL | Why |
|---|---|---|
| JVM memory used | `jvm_memory_used_bytes` | Detect memory leaks / pressure |
| CPU usage | `process_cpu_usage` | Spot CPU-heavy load |
| HTTP request rate | `sum(rate(http_server_requests_seconds_count[1m]))` | Traffic per second |
| Live threads | `jvm_threads_live_threads` | Thread usage / possible blocking |

## Issues resolved
1. **Port 8080 already in use** (Jenkins from another project) → app moved to `server.port=8081`, and the Prometheus target was updated to `host.docker.internal:8081`.
2. **Spring Security would block Prometheus (401)** → `/actuator/health` and `/actuator/prometheus` permitted explicitly, declared before the broader `/api/**` rules.