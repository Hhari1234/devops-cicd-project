# Terraform

[`main.tf`](../../infra/terraform/main.tf) configures local `terraform_data` plus a Kubernetes namespace resource for `devops-iac-lab`. The Kubernetes provider uses the existing `kind-devops-lab` context; the namespace has `prevent_destroy`.

`terraform fmt -check` and `terraform validate` passed in this task. The namespace was absent from the cluster, confirming no apply. A Terraform plan was not run in this task to avoid additional API activity on the unstable local cluster. See the [Terraform guide](../../TERRAFORM_GUIDE.md).
