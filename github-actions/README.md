# GitHub Actions

CI/CD workflows with retry, timeout and matrix builds. Demonstrates production-oriented pipeline patterns.

## Features

- **Timeout**: Jobs bounded by timeout-minutes (15, 20, 5).
- **Retry**: Retry step with max_attempts, retry_wait_seconds.
- **Matrix**: Multi-version builds (Java 17/21, Node 18/20).
- **Cache**: Maven and npm cache for faster builds.

## Workflows

| Workflow | Trigger | Description |
|----------|---------|-------------|
| ci.yml | push, PR | Build with matrix, timeout 15 min |
| deploy.yml | push main, manual | Deploy with timeout 20 min |
| retry-job.yml | manual | Retry pattern demo |

## Architecture

See [ARCHITECTURE.md](ARCHITECTURE.md).

## License

MIT
