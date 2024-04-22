# Terraform Modules

Reusable IaC modules for compute and database. Placeholder structure for AWS/GCP/Azure; replace null_resource with actual providers.

## Features

- **Modular**: compute and database as separate modules.
- **Configurable**: instance_type, engine, instance_class variables.
- **Outputs**: Resource IDs for cross-module reference.

## Architecture

See [ARCHITECTURE.md](ARCHITECTURE.md).

## Usage

```bash
cd examples
terraform init
terraform plan
```

## Modules

| Module | Description |
|--------|-------------|
| compute | Compute instance (placeholder) |
| database | Database instance (placeholder) |

## License

MIT
