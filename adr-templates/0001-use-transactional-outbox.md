# ADR-0001: Use Transactional Outbox for Event Publishing

## Status

Accepted

## Context

Events must be published reliably when domain state changes. Direct publish after DB commit can fail, leaving inconsistent state.

## Decision

Use Transactional Outbox pattern. Write event to outbox table in same transaction as aggregate. Background job polls and publishes. Retry with backoff on failure.

## Consequences

### Positive
- At-least-once delivery
- No dual-write inconsistency
- Retry and timeout configurable

### Negative
- Eventual consistency
- Additional table and job

### Neutral
- Standard pattern in event-driven systems
