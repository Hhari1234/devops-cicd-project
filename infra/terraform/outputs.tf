output "lab_name" {
  description = "The configured name for this local lab."
  value       = terraform_data.lab.output.name
}

output "lab_message" {
  description = "The message stored in the local terraform_data resource."
  value       = terraform_data.lab.output.message
}

output "namespace_name" {
  description = "The isolated Kind namespace managed by this Terraform configuration."
  value       = kubernetes_namespace_v1.iac_lab.metadata[0].name
}
