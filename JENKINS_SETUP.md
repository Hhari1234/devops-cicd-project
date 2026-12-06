# Jenkins Setup and Current State

Audit date: 2026-12-06

## Controller

- URL: `http://localhost:8085`
- Container: `jenkins-lab`
- Jenkins: 2.580.3
- Jenkins data volume: `jenkins-data` (preserved)

Use the authenticated UI. Anonymous API requests may return HTTP 403. Do not
recreate the controller or its volume to address ordinary startup delays.

## SSH Agent

The `docker-agent` node is currently online. Its Jenkins log records:

- SSH connection to `host.docker.internal:2222`
- Host-key match and successful SSH authentication
- Remoting channel started; agent online

Node configuration:

| Setting | Value |
|---|---|
| Container | `jenkins-docker-agent` |
| Host / port | `host.docker.internal` / `2222` |
| SSH user | `jenkins` |
| Credentials ID | `jenkins-agent-key` |
| Remote root | `/home/jenkins/agent` |
| Label | `docker-agent` |
| Host-key strategy | Manually provided key |

The running container's public Ed25519 host key is:

```text
ssh-ed25519 AAAAC3NzaC1lZDI1NTE5AAAAIIyknICHJqwi+QT3ByjNx1eeUA4aPqKkBQeKg82DoY+8 root@jenkins-docker-agent
```

Fingerprint: `SHA256:/6LkITtpTko/04MsJa7dio9uSZjwYacTWrAHE2n9kvI`.
The key type and base64 data must be separated by a space. Keep verification
enabled; do not select **Non verifying**. The private key remains in Jenkins
credentials and is not part of this repository.

The controller and agent are currently on the default Docker bridge and the
configured published host endpoint is working. There is no need to change
their network while the node stays online. If connectivity regresses, first
inspect Docker networks; a dedicated shared network with the agent DNS name
and port 22 is preferable to a hard-coded bridge IP. Do not recreate either
container or volume.

The agent has Docker Engine access through the Docker socket. Restrict its use
to trusted pipeline code; an untrusted build on this agent can control the
local Docker engine.

## Pipeline Job

`Employee-Management-CI` is configured as **Pipeline script from SCM**:

- Repository: `https://github.com/Hhari1234/devops-cicd-project.git`
- Branch: `*/main`
- Script path: `Jenkinsfile`
- Lightweight checkout: disabled

Build #2 checked out `origin/main` at
`9cd3e60422262fb4f5c206bc113ba4306b149af7` and failed with
`Jenkinsfile not found`; PR #17 later added the file to `main`. Build #3
reached the Trivy Filesystem Scan stage but failed with `IndentationError` in
the inline Python secret-report sanitizer. PR #18 replaces it with a
standalone allowlist sanitizer and a separate secret-scan stage. The job
continues to track `*/main`; do not change its branch or run it against
unpublished local files.

The fix is proposed in [PR #18](https://github.com/Hhari1234/devops-cicd-project/pull/18);
do not merge without user approval.

The sanitizer passed Python syntax and synthetic-report tests, plus a
Trivy-secret-scan smoke test on an isolated benign fixture. The local
Declarative Pipeline linter endpoint requires authentication, so the updated
Jenkinsfile has not yet been validated through that endpoint or run as a
Jenkins build. PR #18's GitHub Actions run 47630909392 passed its build,
tests, source/secret scans, sanitizer, and artifact upload; it does not
execute this Jenkins job.

See [JENKINS_PIPELINE.md](./JENKINS_PIPELINE.md) for stages and verification.
