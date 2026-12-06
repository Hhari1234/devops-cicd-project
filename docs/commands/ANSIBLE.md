# Ansible

Ansible is used in this project as a read-only configuration-management lab. The playbook [`ansible/playbook.yml`](../../ansible/playbook.yml) (with [`ansible/inventory.ini`](../../ansible/inventory.ini)) defaults to a local preflight and does not inspect Kind unless explicitly enabled.

**Current status: Ansible is NOT installed on the verification host** (`ansible` / `ansible-playbook` are not on PATH, and `wsl.exe -d Ubuntu` did not provide them). Execution is therefore **Blocked**; the commands below are documented examples, not a recorded successful run. Do not report a check-mode result as verified unless you have actually run it.

## Install / version check (example)

**Windows PowerShell (WSL Bash):**

```powershell
wsl.exe -d Ubuntu -- bash -lc 'ansible --version; ansible-playbook --version'
```

Expected success indicator: both commands print a version string (for example `ansible [core 2.x.x]`). If the command is not found, Ansible is not installed in that WSL distribution.

## Local ping and syntax validation (example)

**Windows PowerShell (invokes WSL Bash):**

```powershell
wsl.exe -d Ubuntu -- bash -lc 'cd /mnt/c/Users/harir/devops-cicd-project/ansible && ansible localhost -i localhost, -c local -m ping && ansible-playbook -i inventory.ini --syntax-check playbook.yml'
```

Expected success indicator: the ping task returns `SUCCESS`, and the syntax check prints `playbook: playbook.yml` with no errors.

## Check mode (example)

```powershell
wsl.exe -d Ubuntu -- bash -lc 'cd /mnt/c/Users/harir/devops-cicd-project/ansible && ansible-playbook -i inventory.ini playbook.yml --check'
```

Expected success indicator: a recap line with `failed=0`. Because Ansible is not installed here, no such result has been captured for this evidence set.

## Troubleshooting

- `ansible: command not found` — Ansible is not installed in the selected WSL distribution; install it there first.
- `wsl.exe` fails — the Ubuntu distribution is not installed or not named `Ubuntu`; run `wsl -l -v`.
- Interpreter-discovery warning — informational; set `ansible_python_interpreter` if it blocks a task.

## Workflow connection and safety

Ansible is an independent local lab, not a step in the GitHub Actions or Jenkins pipelines. Keep `inspect_kind_cluster: false` unless the active context is confirmed as the lab cluster. Never enable tasks that change host configuration without explicit approval. Do not run destructive or privilege-escalating modules.