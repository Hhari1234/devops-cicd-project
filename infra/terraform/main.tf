terraform {
  required_version = ">= 1.6.0"

  required_providers {
    kubernetes = {
      source  = "hashicorp/kubernetes"
      version = "~> 2.0"
    }
  }
}

provider "kubernetes" {
  config_path    = pathexpand(var.kubeconfig_path)
  config_context = var.kube_context
}

resource "terraform_data" "lab" {
  input = {
    name    = var.lab_name
    message = var.lab_message
  }

  triggers_replace = [var.lab_name]
}

resource "kubernetes_namespace_v1" "iac_lab" {
  metadata {
    name = var.namespace_name

    labels = {
      "app.kubernetes.io/managed-by" = "terraform"
      "purpose"                      = "devops-iac-lab"
    }
  }

  lifecycle {
    prevent_destroy = true
  }
}
