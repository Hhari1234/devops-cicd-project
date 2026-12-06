# Terraform

Configuration: [`infra/terraform/`](../../infra/terraform/). Terraform 1.17.2 is installed. These checks do not contact paid cloud services and do not change infrastructure.

```powershell
terraform -chdir=infra/terraform fmt -check -recursive
terraform -chdir=infra/terraform validate
```

Both checks passed during this verification. A plan was not run for this evidence task. If a plan is requested later, review it and verify it contains no unexpected deletes before considering any further action. Do not run `terraform apply` or `terraform destroy`.

The Kubernetes namespace resource has `prevent_destroy = true`. Do not remove that guard to make a plan succeed.
