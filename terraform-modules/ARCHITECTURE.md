# Terraform Modules - Architecture

## Module Structure

```
terraform-modules/
  modules/
    compute/
      main.tf
      variables.tf
    database/
      main.tf
  examples/
    main.tf
```

## Flow

```
examples/main.tf
    |
    +---> module compute (instance_type, name)
    |
    +---> module database (engine, instance_class, name)
```

Replace null_resource with aws_instance, aws_db_instance, etc. for production use.
