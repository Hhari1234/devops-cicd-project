# Ansible Local Lab

The Ansible preflight targets only localhost under Ubuntu 26.04 WSL. Ansible
Core 2.20.1 is installed in the `Ubuntu` distribution; it is not available in
the default `docker-desktop` WSL distribution.

The default playbook checks required project files and Java, Maven, the
Docker CLI, Trivy, and kubectl availability. Kind inspection is opt-in with
`-e inspect_kind_cluster=true`; it asserts the active context is
`kind-devops-lab` and pins subsequent reads to that context. The current WSL
configuration exposes only `docker-desktop`, so leave Kind inspection
disabled there. The playbook does not apply manifests, change services, read
Secret data, or display workload configuration.

Read-only checks:

```bash
cd /mnt/c/Users/harir/devops-cicd-project/ansible
ansible-playbook -i inventory.ini playbook.yml --syntax-check
ansible-playbook -i inventory.ini playbook.yml --check
```

Run the same playbook without `--check` for its read-only preflight; all
commands are explicitly marked as non-changing and remain safe in check mode.
Do not enable Kind inspection until the intended context is configured.
Terraform and Helm are installed on Windows and should be validated from
PowerShell, not assumed to be available inside the Ubuntu WSL path.

`host-automation-examples.yml` shows opt-in examples for a temporary
configuration file, APT package, locked non-login user, and service. Its
`apply_demo_changes` default is `false`; syntax-check and check-mode are safe.
Do not set the flag to `true` for the project audit. No host configuration
changes were applied.
