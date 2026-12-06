# Ansible

Ansible Core 2.20.1 runs inside Ubuntu WSL. The playbook [`ansible/playbook.yml`](../../ansible/playbook.yml) defaults to a read-only preflight and does not inspect Kind unless explicitly enabled.

## Local ping and syntax validation

**Windows PowerShell:**

```powershell
wsl.exe -d Ubuntu -- bash -lc 'cd /mnt/c/Users/harir/devops-cicd-project/ansible && ansible localhost -i localhost, -c local -m ping && ansible-playbook -i inventory.ini --syntax-check playbook.yml'
```

## Check mode

```powershell
wsl.exe -d Ubuntu -- bash -lc 'cd /mnt/c/Users/harir/devops-cicd-project/ansible && ansible-playbook -i inventory.ini playbook.yml --check'
```

Verified result: syntax check passed; check-mode recap was `ok=10 changed=0 unreachable=0 failed=0 skipped=9`. The skipped tasks are the opt-in Kind inspection. Ansible reported an interpreter-discovery informational warning during local ping.

Keep `inspect_kind_cluster: false` unless the active context is confirmed as `kind-devops-lab`. Do not enable tasks that change host configuration without explicit approval.
