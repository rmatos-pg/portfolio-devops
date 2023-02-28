# GitHub Actions - Architecture

## Flow Diagram

```
+--------+   push/PR    +------------------+
| Git    | -----------> | CI workflow      |
+--------+              | timeout: 15 min  |
                        +--------+---------+
                                 |
                        +--------+--------+
                        | Matrix: Java    |
                        | 17, 21 | Node   |
                        | 18, 20         |
                        +--------+--------+
                                 |
                        +--------+--------+
                        | Build steps     |
                        | (retry on fail) |
                        +-----------------+

+--------+   push main  +------------------+
| Git    | -----------> | Deploy workflow  |
+--------+   manual     | timeout: 20 min |
                        +------------------+
```

## Retry and Timeout

- **Job timeout**: Each job has timeout-minutes.
- **Step retry**: retry-job uses nick-fields/retry (3 attempts, 10s wait).
- **Step timeout**: Deploy steps have timeout-minutes.
