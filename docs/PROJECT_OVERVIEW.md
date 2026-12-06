# Project Overview

This repository is a Java 21 and Maven DevOps lab built around a small Employee Management HTTP application. It contains actual CI workflows, Docker packaging, a Jenkins pipeline, local infrastructure exercises, and a Prometheus/Grafana monitoring stack.

## What the application actually implements

- A JDK `HttpServer` in [`App.java`](../src/main/java/com/devops/App.java) serves a greeting at `/` and a read-only database count at `/db`.
- The `/db` route issues `SELECT COUNT(*) FROM employees` through PostgreSQL JDBC.
- `PORT` takes precedence over `SERVER_PORT`, with `8080` as the fallback.
- The source tree has one application class and one JUnit class. It does **not** contain separate employee entity/model, REST controller, service, or repository classes, and it does not implement employee CRUD endpoints.

## Current verified snapshot

Evidence collected on 2026-12-06:

| Area | Verified result |
|---|---|
| Java/Maven | `mvn -B verify` succeeded; 8 tests passed |
| JaCoCo | 23/66 lines covered (34.8%); 2/12 branches covered (16.7%) |
| GitHub Actions | Main run [47639520500](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47639520500) passed build, tests/security, image scan, and Docker Hub push |
| Docker Hub | `latest` and main SHA tag `3d80a4b9080009002de845d724981e168591c2e2` resolve to `sha256:6b6f29b32053a460816943b3e039fadd11631b72e20f71ef329e5fee0059a135` (`linux/amd64`) |
| Jenkins | The public `jenkins-5` image tag exists. Anonymous Jenkins API access returned 403, so the authenticated build page and stage view were not verified in this run |
| Terraform | `fmt -check` and `validate` passed; no plan or apply was run in this documentation task |
| Ansible | Read-only check-mode passed with `changed=0`, `failed=0`; optional Kind inspection was skipped |
| Kubernetes/Helm | Kind node and API readiness checks passed; Helm release is deployed 1/1, with 10 pod restarts at inspection |
| Monitoring | One Prometheus target, `node-exporter:9100`, is active and `up`; Grafana's 11-panel automated dashboard is provisioned |

See the [project architecture](PROJECT_ARCHITECTURE.md), [end-to-end code flow](END_TO_END_CODE_FLOW.md), and [evidence register](PROJECT_EVIDENCE.md) for boundaries and limitations.

## Existing implementation guides

The repository already has detailed guides. These portfolio pages summarize and link to them rather than copying all command references:

- [Implementation commands](../DEVOPS_IMPLEMENTATION_GUIDE.md)
- [Docker and Compose](../DOCKER_GUIDE.md)
- [Jenkins setup](../JENKINS_SETUP.md) and [pipeline](../JENKINS_PIPELINE.md)
- [Trivy security](../SECURITY_TRIVY.md)
- [Terraform](../TERRAFORM_GUIDE.md), [Ansible](../ANSIBLE_GUIDE.md), and [Kubernetes/Helm](../KUBERNETES_GUIDE.md)
- [Prometheus and Grafana](../MONITORING_GUIDE.md)

## Code walkthroughs

- [Java application](code-walkthrough/JAVA_APPLICATION.md) and [Maven build](code-walkthrough/MAVEN_BUILD.md)
- [JUnit testing](code-walkthrough/UNIT_TESTING.md), [Docker build](code-walkthrough/DOCKER_BUILD.md), and [GitHub Actions](code-walkthrough/GITHUB_ACTIONS.md)
- [Jenkins pipeline](code-walkthrough/JENKINS_PIPELINE.md) and [security scanning](code-walkthrough/SECURITY_SCANNING.md)
- [Terraform](code-walkthrough/TERRAFORM.md), [Ansible](code-walkthrough/ANSIBLE.md), [Kubernetes](code-walkthrough/KUBERNETES.md), and [Helm](code-walkthrough/HELM.md)
- [Monitoring](code-walkthrough/MONITORING.md)
