# Ansible Local Lab

The Ansible exercise targets only localhost under Ubuntu 26.04 WSL. Ansible
Core 2.20.1 is installed in the `Ubuntu` distribution; it is not available in
the default `docker-desktop` WSL distribution.

Read-only checks:

```bash
cd /mnt/c/Users/harir/devops-cicd-project/ansible
ansible-playbook -i inventory.ini playbook.yml --syntax-check
ansible-playbook -i inventory.ini playbook.yml --check
```

The playbook gathers facts and service status and displays sample
configuration. The last check-mode run reported `changed=0`, `failed=0`,
`unreachable=0`.

`host-automation-examples.yml` shows opt-in examples for a temporary
configuration file, APT package, locked non-login user, and service. Its
`apply_demo_changes` default is `false`; syntax-check and check-mode are safe.
Do not set the flag to `true` for the project audit. No host configuration
changes were applied.
