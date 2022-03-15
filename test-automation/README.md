# Test Automation

Unit and integration test examples with timeout and retry patterns. JUnit 5, Awaitility for async assertions.

## Features

- **Timeout**: @Timeout on tests (1-2 seconds).
- **Retry**: Awaitility for eventual consistency (poll, atMost).
- **Unit**: Calculator tests.
- **Integration**: Retry-style assertions.

## Architecture

See [ARCHITECTURE.md](ARCHITECTURE.md).

## Run

```bash
mvn test
```

## License

MIT
