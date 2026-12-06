output "lab_name" {
  description = "The configured name for this local lab."
  value       = terraform_data.lab.output.name
}

output "lab_message" {
  description = "The message stored in the local terraform_data resource."
  value       = terraform_data.lab.output.message
}
