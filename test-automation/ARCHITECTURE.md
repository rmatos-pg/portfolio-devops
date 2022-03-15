# Test Automation - Architecture

## Test Structure

```
test-automation/
  src/test/java/
    CalculatorTest      (unit, @Timeout)
    RetryIntegrationTest (awaitility, poll, atMost)
```

## Patterns

- **Timeout**: JUnit @Timeout prevents hanging tests.
- **Retry**: Awaitility.await() with pollInterval and atMost for flaky/async scenarios.
