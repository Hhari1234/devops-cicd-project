# Terraform Local Lab

The Terraform exercise under [infra/terraform](./infra/terraform) retains its
local `terraform_data` example and adds the HashiCorp Kubernetes provider for
an isolated `devops-iac-lab` namespace in the existing `kind-devops-lab`
cluster. Provider version selection is locked in
`infra/terraform/.terraform.lock.hcl`. No cloud provider, remote backend, AWS
credential, or billable infrastructure is involved.

Run from the Terraform directory:

```powershell
Set-Location C:\Users\harir\devops-cicd-project\infra\terraform
terraform init -backend=false
terraform fmt -check
terraform validate
terraform plan -input=false -refresh=false
```

The provider reads the current user's kubeconfig and explicitly selects
`kind-devops-lab`. The plan is expected to show a new namespace and the local
`terraform_data` example; review it before any future change. This workflow
does not run `apply` or `destroy`. The namespace has `prevent_destroy`
enabled to guard against accidental deletion.

Do not apply this configuration while the Kind control plane is unstable.
To experiment safely, adjust `lab_name` or `lab_message` and review the plan.
Do not add real cloud providers or apply this configuration without explicit
authorization.
