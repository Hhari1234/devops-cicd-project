# DevOps Troubleshooting

## Jenkins Is Slow or Initially Unreachable

- Check `docker ps -a --filter name=jenkins-lab` and `docker logs --tail 100 jenkins-lab`.
- Check resource state with `docker stats --no-stream jenkins-lab` and `docker inspect jenkins-lab --format '{{.State.Status}} {{.State.OOMKilled}} {{.RestartCount}}'`.
- The controller is currently responsive and authenticated Jenkins UI access is available. The controller and agent containers are running.
- Do not delete/recreate the controller or its `jenkins-data` volume. Wait for startup and inspect logs before considering any restart.
- Anonymous Jenkins API access may return HTTP 403; use the authenticated UI. The `docker-agent` node is currently online. The job is configured for Pipeline from SCM, but its latest build failed because `Jenkinsfile` is missing from `main`.

## Jenkins Agent SSH

- Agent container: `jenkins-docker-agent`; host port `2222`.
- SSH username `jenkins`; remote root `/home/jenkins/agent`.
- The host key from the running container and SSH port 2222 match; fingerprint: `SHA256:/6LkITtpTko/04MsJa7dio9uSZjwYacTWrAHE2n9kvI`.
- The saved node uses **Manually provided key** with correctly separated key type and data. Its connection log reports the key matched, authentication succeeded, and the remoting channel started.
- The controller currently reaches `host.docker.internal:2222`; no network or endpoint change is required while this remains healthy. If it fails later, prefer a dedicated shared Docker network and agent DNS on port 22 over a transient bridge IP. Never use **Non verifying**.
- Verified public host key: `ssh-ed25519 AAAAC3NzaC1lZDI1NTE5AAAAIIyknICHJqwi+QT3ByjNx1eeUA4aPqKkBQeKg82DoY+8`.
- The agent has Docker socket access. Anyone able to run untrusted jobs on it can control the local Docker engine; use it only for trusted project builds.

## Existing Compose API Container Does Not Start

- `compose-postgres` was started in place, using its existing volume. `pg_isready` succeeded and a read-only query confirmed 2 employee rows.
- `compose-java-api` remains stopped. Docker reports a missing Docker Desktop/WSL-generated bind-mount source for its existing secret mount.
- A newly named isolated verification container using a Windows-path read-only mount of the same secret file started successfully; `/` and the read-only `/db` count query returned HTTP 200 and count 2.
- The existing container, Compose configuration, secret file, and database were not recreated or changed. The evidence points to a stale Docker Desktop WSL mount translation on the old container, not a bad database or missing source file. Recreating the existing API container to refresh its mount still requires approval.

## Kind Control Plane Restarts

- The first `devops-lab` node limit (1 CPU / 1.5 GiB) caused API timeouts. Increasing only the new Kind node to 2 CPU / 2 GiB improved startup, but did not eliminate resource pressure.
- Current check: the node is Ready and API `/readyz?verbose` passes. The controller-manager and scheduler each show 12 restarts. Recent events include API readiness failures, controller-manager liveness failures, and leadership reacquisition; both components are currently Running. The previous terminated container logs were unavailable when queried.
- The control-plane container remains capped at 2 CPU / 2 GiB. A recent `docker stats` sample showed it using about 773 MiB and 65% CPU; do not raise the configured limit without approval. The raw deployment is scaled to zero and the Helm deployment remains active at 1/1.
- The existing `docker-desktop` Kubernetes context was not modified.

## Node Exporter Does Not Start on Docker Desktop

- The initial `/` bind mount used `rslave`, which Docker Desktop rejected because the path was not a shared/slave mount.
- After approval, only the newly created `local-monitoring-node-exporter` container was recreated without the propagation flag. Prometheus now reports its `up` metric as 1.

## Trivy Image Java Database

- A full image scan attempted to download Trivy's Java DB, approximately 965 MiB, and was stopped to avoid excessive download/resource usage.
- `--skip-java-db-update` cannot be used for a first scan with Java libraries included.
- The verified image scan uses `--pkg-types os`; Maven dependencies are scanned from `pom.xml` by the filesystem scanner. The final OS scan had no HIGH/CRITICAL findings.
- Never archive raw secret-scan output. The Jenkins pipeline sanitizes reports to omit matched values.

## LocalStack

- The official [LocalStack auth-token guide](https://docs.localstack.cloud/aws/getting-started/auth-token/) states that an auth token is mandatory to start the container.
- The official pricing page lists a free Hobby plan, but no LocalStack account/token was available or created. LocalStack was therefore not started.
