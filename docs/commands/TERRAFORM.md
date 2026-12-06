# Terraform

**What it does:** Terraform is an infrastructure-as-code tool that provisions and manages cloud and Kubernetes resources from declarative `.tf` files.

**Why in this project:** It is an infrastructure lab that provisions a `devops-iac-lab` namespace on the local Kind cluster. It is a separate lab, not a step in the GitHub Actions or Jenkins pipelines.

**Shell:** Windows PowerShell (commands are identical in WSL Bash).

**Install / version check:**

```powershell
terraform version
```

Expected: a `Terraform v1.x.x` line. This verification used Terraform 1.17.2.

## Read-only checks (safe)

Configuration: [`infra/terraform/`](../../infra/terraform/). These checks do not contact paid cloud services and do not change infrastructure.

```powershell
terraform -chdir=infra/terraform fmt -check -recursive
terraform -chdir=infra/terraform validate
```

Expected success indicators: `fmt -check` prints nothing and exits 0 when formatting is correct; `validate` prints `Success! The configuration is valid.` Both passed during this verification (see [`terraform-validation.png`](../screenshots/10-terraform/terraform-validation.png)).

## Plan-only (no apply)

```powershell
terraform -chdir=infra/terraform plan -no-color -input=false
```

Expected: an execution plan summary such as `Plan: 2 to add`. Review it and verify it contains no unexpected deletes. A plan-only capture exists at [`terraform-plan.png`](../screenshots/10-terraform/terraform-plan.png). **Do not run `terraform apply` or `terraform destroy`.**

## Troubleshooting

- `fmt -check` exits non-zero — run `terraform -chdir=infra/terraform fmt` to see the diff, then re-check.
- `validate` fails to find providers — run `terraform -chdir=infra/terraform init` first (downloads providers; no cloud resources).
- Lock/state errors — do not force-unlock; inspect `.terraform.lock.hcl` and state first.

## Workflow connection and safety

Terraform is an independent local lab. The Kubernetes namespace resource has `prevent_destroy = true`; do not remove that guard to make a plan succeed. Never run `apply`/`destroy` to create evidence.