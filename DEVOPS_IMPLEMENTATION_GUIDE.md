# DevOps Implementation Guide

Commands in this guide are local-only unless explicitly noted. Never run
`docker compose down -v`, delete existing volumes, apply Terraform, manually
publish a Docker image from the local lab, or change production. CI publishing
is credential-gated and runs only after its configured scans succeed. Git
changes belong on a feature branch and must be reviewed before merge.

## Java Build and Coverage (PowerShell)

```powershell
Set-Location C:\Users\harir\devops-cicd-project
mvn clean verify
```

JUnit reports are under `target/surefire-reports/`; JaCoCo HTML/XML reports are under `target/site/jacoco/`.

## Local Docker Build and Test (PowerShell)

```powershell
Set-Location C:\Users\harir\devops-cicd-project
$runId = Get-Date -Format 'yyyyMMddHHmmss'
$image = "devops-cicd-project:local-lab-$runId"
$container = "devops-api-verify-$runId"
docker build --tag $image --file Dockerfile .
docker run -d --name $container --publish 127.0.0.1:18082:8080 --memory 256m --cpus 0.50 $image
curl.exe -i http://127.0.0.1:18082/
docker stop $container
```

Use a fresh run ID and unused loopback port for each run. The two existing
verification containers are stopped and retained. A separate read-only
connectivity check returned HTTP 200 from `/` and `/db`; `/db` reported the
existing count of 2. that container mounted the existing secret file
read-only; the file contents were not displayed. The local verification did
not publish an image. The main-branch GitHub Actions workflow subsequently
published the scanned `latest` and commit-SHA tags; see [DOCKER_GUIDE.md](./DOCKER_GUIDE.md).

## Trivy Scans (PowerShell)

The local source/config scan excludes private environment/secret files and unrelated build/runtime trees:

```powershell
trivy fs --scanners vuln,misconfig --severity HIGH,CRITICAL --ignore-unfixed `
  --skip-files .env --skip-files .env.neon --skip-dirs .git --skip-dirs secrets `
  --skip-dirs target --skip-dirs oracleJdk-27 --format json `
  --output target\trivy-fs-results.json --exit-code 1 .
```

The Jenkinsfile generates a sanitized secret report; it never archives the raw scanner matches. The local Trivy image scan checks OS packages:

```powershell
trivy image --scanners vuln --pkg-types os --skip-java-db-update `
  --severity HIGH,CRITICAL --ignore-unfixed --format json `
  --output target\trivy-image-results.json --exit-code 1 `
  devops-cicd-project:local-lab-20261206
```

The Java library dependencies are inspected from `pom.xml` during the filesystem scan. The large Trivy Java database is intentionally not downloaded.

## Terraform Local Plan (PowerShell)

```powershell
Set-Location C:\Users\harir\devops-cicd-project\infra\terraform
terraform init -backend=false
terraform fmt -check
terraform validate
terraform plan -input=false -refresh=false
```

The configuration retains the local `terraform_data` example and plans an
isolated `devops-iac-lab` namespace in the existing Kind cluster. Review the
plan; do not run `terraform apply` while the cluster is unstable.

## Ansible Read-Only Lab (Ubuntu WSL)

```bash
cd /mnt/c/Users/harir/devops-cicd-project/ansible
ansible-playbook -i inventory.ini playbook.yml --syntax-check
ansible-playbook -i inventory.ini playbook.yml --check
```

The read-only playbook checks project files and local tool availability.
Optional Kind inspection is disabled by default and requires the explicit
`inspect_kind_cluster=true` variable plus the expected context. The separate
`host-automation-examples.yml` demonstrates package, locked-user, service,
and `/tmp` configuration tasks, but defaults `apply_demo_changes` to false:

```bash
ansible-playbook -i inventory.ini host-automation-examples.yml --syntax-check
ansible-playbook -i inventory.ini host-automation-examples.yml --check
```

No package, user, service, or host configuration changes were applied.

## Kind and Helm (PowerShell)

The existing Docker Desktop cluster remains separate. Use the `kind-devops-lab` context:

```powershell
Set-Location C:\Users\harir\devops-cicd-project
kind get clusters
kubectl --context kind-devops-lab get nodes,pods -A
helm status devops-api --kube-context kind-devops-lab --namespace devops-helm
```

The image is local-only (`devops-cicd-project:local`) and loaded into Kind. To keep load low under the fixed 2 CPU / 2 GiB node limit, run either the raw Kubernetes deployment or the Helm release, not both. The current lab keeps Helm active and has the raw deployment scaled to zero:

```powershell
kubectl --context kind-devops-lab --namespace default scale deployment/devops-api --replicas=0
kubectl --context kind-devops-lab --namespace devops-helm rollout status deployment/devops-api
```

Both deployment templates use `/` for probes because `/db` requires PostgreSQL, which is not deployed in this cluster.

To test the raw-manifest service locally:

```powershell
kubectl --context kind-devops-lab port-forward --address 127.0.0.1 service/devops-api 18083:8080
curl.exe -i http://127.0.0.1:18083/
```

Use the `devops-helm` namespace when port-forwarding the Helm release. The Kubernetes Secret contains a placeholder only; replace it securely before configuring a database. Do not commit credentials.

## Monitoring (PowerShell)

```powershell
Set-Location C:\Users\harir\devops-cicd-project
docker compose -f monitoring\compose.yaml config --quiet
docker compose -f monitoring\compose.yaml up -d
curl.exe http://127.0.0.1:19090/-/healthy
curl.exe http://127.0.0.1:13000/api/health
```

Prometheus, Grafana, and Node Exporter use distinct container names, network, ports, and volumes. Prometheus and Grafana bind to loopback. Grafana offers anonymous read-only dashboards. To stop only this lab while keeping its named volumes:

```powershell
docker compose -f monitoring\compose.yaml stop
```

Node Exporter reports Docker Desktop's Linux VM/container host metrics.

## Jenkins Setup

The authenticated Jenkins dashboard is at `http://localhost:8085`. The
`docker-agent` node is currently online. Its log records a successful SSH
host-key match, authentication, and remoting channel startup. The configured
host `host.docker.internal:2222` is currently reachable from the controller;
no additional Docker network was needed.

The node uses credential ID `jenkins-agent-key`, remote root
`/home/jenkins/agent`, label `docker-agent`, and **Manually provided key**
verification. The saved public key has the required space between its type and
key data. Fingerprint:
`SHA256:/6LkITtpTko/04MsJa7dio9uSZjwYacTWrAHE2n9kvI`.
Do not use non-verifying host-key mode or expose private-key contents.

`Employee-Management-CI` is already configured for **Pipeline script from
SCM**, repository
`https://github.com/Hhari1234/devops-cicd-project.git`, branch `*/main`, and
script path `Jenkinsfile`. Its latest build (#2) failed because Jenkins could
not find `Jenkinsfile` on `main`. The local pipeline is being proposed on a
feature branch; do not run the main-branch job until the pull request is
reviewed and explicitly merged. See [JENKINS_SETUP.md](./JENKINS_SETUP.md) and
[JENKINS_PIPELINE.md](./JENKINS_PIPELINE.md).

## AWS CLI and LocalStack

Windows AWS CLI 2.43.3 is installed. `aws configure list-profiles` returned zero profiles. No credential/config file contents or AWS environment-variable values were inspected, and no AWS account API calls or cloud resources were used.

Use output skeletons for offline command-shape practice; explicitly supply a region because the machine has no default region. These commands do not call AWS:

```powershell
aws ec2 describe-vpcs --generate-cli-skeleton output --region us-east-1
aws ec2 describe-subnets --generate-cli-skeleton output --region us-east-1
aws ec2 describe-security-groups --generate-cli-skeleton output --region us-east-1
aws ec2 describe-instances --generate-cli-skeleton output --region us-east-1
aws iam list-users --generate-cli-skeleton input --region us-east-1
aws s3api list-buckets --generate-cli-skeleton output --region us-east-1
```

With an explicitly configured, authorized AWS account, the following are read-only live examples; they were not run here:

```powershell
aws sts get-caller-identity
aws iam list-users
aws s3 ls
aws ec2 describe-vpcs
aws ec2 describe-subnets
aws ec2 describe-security-groups
aws ec2 describe-instances
```

Architecture exercise only: design a VPC across two Availability Zones, public subnets for an internet-facing load balancer, private application subnets, and isolated database subnets. Restrict security-group flows to load balancer → application → database. NAT gateways and managed databases may incur charges; do not provision them for this exercise.

LocalStack is not installed or running. Its current [auth-token documentation](https://docs.localstack.cloud/aws/getting-started/auth-token/) requires an auth token to start; the [pricing page](https://www.localstack.cloud/pricing) lists a free Hobby plan, but no account or token was created. LocalStack mock-service exercises remain pending that external requirement.

## Guide Index

See the focused guides for [Docker](./DOCKER_GUIDE.md),
[Trivy](./SECURITY_TRIVY.md), [Terraform](./TERRAFORM_GUIDE.md),
[Ansible](./ANSIBLE_GUIDE.md), [Kubernetes and Helm](./KUBERNETES_GUIDE.md),
[monitoring](./MONITORING_GUIDE.md), [AWS and LocalStack](./AWS_LOCALSTACK_GUIDE.md),
and the [full architecture](./COMPLETE_PROJECT_ARCHITECTURE.md).
