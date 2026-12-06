resource "terraform_data" "lab" {
  input = {
    name    = var.lab_name
    message = var.lab_message
  }

  triggers_replace = [var.lab_name]
}
