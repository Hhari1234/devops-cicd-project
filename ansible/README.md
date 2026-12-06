# Safe local Ansible practical lab

This playbook targets only `localhost` using Ansible's local connection. It
gathers Linux/system facts and service status, prints example configuration,
and reads this directory's README metadata with `stat`. It does not write
files, manage services, require privilege escalation, install packages, or
contact remote hosts.

## Requirements

- Ansible Core on Linux, including Ubuntu under WSL

## Run safely

From this directory, check syntax and run the observation-only playbook:

```sh
ansible-playbook -i inventory.ini playbook.yml --syntax-check
ansible-playbook -i inventory.ini playbook.yml
```

The playbook consists only of read-only status collection and `debug` tasks;
it can also be run in check mode:

```sh
ansible-playbook -i inventory.ini playbook.yml --check
```

`host-automation-examples.yml` contains opt-in examples for configuration
files, an APT package, a locked non-login user, and a service. Its
`apply_demo_changes` variable defaults to `false`, so the default run does not
change the WSL host:

```bash
ansible-playbook -i inventory.ini host-automation-examples.yml --syntax-check
ansible-playbook -i inventory.ini host-automation-examples.yml --check
```

Applying those host changes requires explicitly setting
`-e apply_demo_changes=true`; review the playbook first. The package, user,
service, and `/tmp` file are demonstrations only. No host changes were applied
for this project.
