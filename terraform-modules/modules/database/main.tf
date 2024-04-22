variable "engine" {
  description = "Database engine"
  type        = string
  default     = "postgres"
}

variable "instance_class" {
  description = "Instance class"
  type        = string
  default     = "db.t3.micro"
}

variable "name" {
  description = "Resource name prefix"
  type        = string
}

resource "null_resource" "database_placeholder" {
  triggers = {
    name  = var.name
    engine = var.engine
  }
}

output "database_id" {
  value = null_resource.database_placeholder.id
}
