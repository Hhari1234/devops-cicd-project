# Terraform Local Lab

The Terraform exercise under [infra/terraform](./infra/terraform) uses only
Terraform's built-in `terraform_data` resource. It has no cloud provider,
backend, AWS credential, or billable infrastructure requirement.

Run from the Terraform directory:

```powershell
Set-Location C:\Users\harir\devops-cicd-project\infra\terraform
terraform init -backend=false
terraform fmt -check
terraform validate
terraform plan -input=false -refresh=false
```

Verified with Terraform 1.17.2: formatting and validation passed; the plan
showed 1 add, 0 change, and 0 destroy. No `apply` or `destroy` was run.
`terraform_data` stores the sample input in local Terraform state only.

To experiment safely, adjust `lab_name` or `lab_message` and review the plan.
Do not add real cloud providers or apply this configuration without explicit
authorization.
