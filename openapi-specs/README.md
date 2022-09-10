# OpenAPI Specs

OpenAPI 3.0 specifications for portfolio APIs. Documents idempotency headers, request/response schemas.

## Features

- **OpenAPI 3.0.3**: Standard spec format.
- **Idempotency**: Idempotency-Key header documented.
- **Validation**: Use with swagger-codegen or openapi-generator.

## Specs

| File | API |
|------|-----|
| order-api.yaml | Order service |
| payment-api.yaml | Payment service |

## Usage

```bash
# Validate with spectral
npx @stoplight/spectral-cli lint order-api.yaml
```

## License

MIT
