variable "instance_type" {
  description = "EC2 instance type"
  type        = string
  default     = "t3.micro"
}

variable "name" {
  description = "Resource name prefix"
  type        = string
}

resource "null_resource" "compute_placeholder" {
  triggers = {
    name = var.name
    type = var.instance_type
  }
}

output "compute_id" {
  value = null_resource.compute_placeholder.id
}
