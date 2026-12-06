# devops-cicd-project
Hands-on Java CI/CD project using Maven and GitHub Actions

## Java API runtime configuration

The API listens on `PORT` when set, then falls back to `SERVER_PORT`, and
defaults to `8080`. For Neon PostgreSQL, set `DB_SSLMODE=require` along with
the existing `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, and `DB_PASSWORD`
environment variables. Local Docker Compose can continue using
`SERVER_PORT` and `DB_PASSWORD_FILE`.

## DevOps labs and operations guides

- [Project overview and verified status](./docs/PROJECT_OVERVIEW.md)
- [Project architecture](./docs/PROJECT_ARCHITECTURE.md) and [end-to-end code flow](./docs/END_TO_END_CODE_FLOW.md)
- [Evidence register and screenshot checklist](./docs/PROJECT_EVIDENCE.md) and [capture instructions](./docs/screenshots/README.md)
- [Screenshot guide and completion report](./docs/PROJECT_SCREENSHOT_GUIDE.md) and [end-to-end pipeline evidence](./docs/END_TO_END_PIPELINE_EVIDENCE.md)
- [Command reference](./docs/commands/COMMAND_REFERENCE.md) with focused guides for each technology
- [DevOps implementation summary](./docs/DEVOPS_IMPLEMENTATION.md), [technology explanations](./docs/TECHNOLOGY_EXPLANATION.md), and [troubleshooting](./docs/TROUBLESHOOTING.md)
- [Project status and verification evidence](./DEVOPS_PROJECT_STATUS.md)
- [Architecture](./COMPLETE_PROJECT_ARCHITECTURE.md)
- [Implementation commands](./DEVOPS_IMPLEMENTATION_GUIDE.md)
- [Installed tools and services](./DEVOPS_INSTALLATION_INVENTORY.md)
- [Jenkins setup](./JENKINS_SETUP.md) and [pipeline stages](./JENKINS_PIPELINE.md)
- [Docker](./DOCKER_GUIDE.md) and [Trivy security](./SECURITY_TRIVY.md)
- [Terraform](./TERRAFORM_GUIDE.md) and [Ansible](./ANSIBLE_GUIDE.md)
- [Kubernetes and Helm](./KUBERNETES_GUIDE.md)
- [Prometheus and Grafana](./MONITORING_GUIDE.md)
- [AWS CLI and LocalStack](./AWS_LOCALSTACK_GUIDE.md)
- [Troubleshooting](./DEVOPS_TROUBLESHOOTING.md)
