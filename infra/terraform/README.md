# Local Terraform practical lab

This exercise uses Terraform's built-in `terraform_data` resource only. It
does not configure cloud providers, create remote infrastructure, or require
credentials. The resource stores input in Terraform state; it does not change
the host.

## Requirements

- Terraform 1.4 or newer

## Try it

From this directory, initialize the local working directory, check the
configuration, and review the plan:

```sh
terraform init -backend=false
terraform fmt -check
terraform validate
terraform plan -input=false -refresh=false
```

The plan is intentionally not applied. Edit `lab_name` or `lab_message` in
`variables.tf`, or pass a value such as
`-var='lab_name=practice-run'` to `terraform plan` to inspect a different plan.
`triggers_replace` makes a name change visible as a replacement in the plan.

No `terraform apply` command is needed for this lab.
