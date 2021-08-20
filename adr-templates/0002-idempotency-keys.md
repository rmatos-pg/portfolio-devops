# ADR-0002: Idempotency Keys for Mutating Operations

## Status

Accepted

## Context

Clients may retry POST/PUT. Without idempotency, duplicate requests create duplicate side effects.

## Decision

Require Idempotency-Key header for mutating operations. Store key with response; on duplicate key return cached response. TTL 24h.

## Consequences

### Positive
- Safe retries
- No duplicate orders/payments

### Negative
- Storage for keys
- Client must generate keys

### Neutral
- Industry standard (Stripe, etc.)
