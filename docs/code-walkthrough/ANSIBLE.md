# Ansible

[`inventory.ini`](../../ansible/inventory.ini) targets only localhost. [`playbook.yml`](../../ansible/playbook.yml) checks required files and local Java, Maven, Docker, Trivy, and kubectl availability. Optional Kind inspection is disabled by default. [`host-automation-examples.yml`](../../ansible/host-automation-examples.yml) defaults `apply_demo_changes` to false.

The default playbook passed syntax and check-mode validation: `changed=0`, `failed=0`, `unreachable=0`. Kind inspection was skipped. No host configuration or Kubernetes resources were changed.
