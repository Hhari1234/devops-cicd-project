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

variable "namespace_name" {
  description = "Name of the isolated namespace managed by the local Kind lab."
  type        = string
  default     = "devops-iac-lab"

  validation {
    condition     = length(var.namespace_name) <= 63 && can(regex("^[a-z0-9]([-a-z0-9]*[a-z0-9])?$", var.namespace_name))
    error_message = "namespace_name must be a valid Kubernetes namespace name."
  }
}

variable "kube_context" {
  description = "Existing kubeconfig context used for the plan-only Kind lab."
  type        = string
  default     = "kind-devops-lab"
}

variable "kubeconfig_path" {
  description = "Path to the existing kubeconfig; '~' expands to the current user's home."
  type        = string
  default     = "~/.kube/config"
}
