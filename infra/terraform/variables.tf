variable "lab_name" {
  description = "Name used to identify this local Terraform exercise."
  type        = string
  default     = "local-practical-lab"

  validation {
    condition     = can(regex("^[a-z0-9-]{3,32}$", var.lab_name))
    error_message = "lab_name must be 3-32 lowercase letters, digits, or hyphens."
  }
}

variable "lab_message" {
  description = "A short message stored in the local terraform_data resource."
  type        = string
  default     = "Plan a local-only Terraform lab."

  validation {
    condition     = length(var.lab_message) > 0 && length(var.lab_message) <= 120
    error_message = "lab_message must contain between 1 and 120 characters."
  }
}
